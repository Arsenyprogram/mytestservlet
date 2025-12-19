package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.models.Psychologist;
import ru.itis.psyhelp.models.User;
import ru.itis.psyhelp.services.PsychologistService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/psychologist/profile")
public class PsychologistProfileServlet extends HttpServlet {

    private PsychologistService psychologistService;

    @Override
    public void init() throws ServletException {
        this.psychologistService = (PsychologistService) getServletContext().getAttribute("psychologistService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");

        Psychologist psychologist = psychologistService.findByUserId(user.getId());

        req.setAttribute("psychologist", psychologist);
        req.getRequestDispatcher("/WEB-INF/views/psychologists/profile.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");

        String experience = req.getParameter("experience");
        String costStr = req.getParameter("cost");
        double cost = 0;

        try {
            cost = Double.parseDouble(costStr);
        } catch (NumberFormatException ignored) {}

        String name = req.getParameter("name");

        Psychologist psychologist = psychologistService.findByUserId(user.getId());
        if (psychologist == null) {
            psychologist = new Psychologist();
            psychologist.setUserId(user.getId());
            psychologist.setExperience(experience);
            psychologist.setCost(cost);
            psychologist.setVerified(false);
            psychologist.setName(name);
            psychologistService.create(psychologist);
        } else {
            psychologist.setExperience(experience);
            psychologist.setCost(cost);
            psychologist.setName(name);
            psychologistService.update(psychologist);
        }

        resp.sendRedirect("/psychologist/profile");
    }
}
