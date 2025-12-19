package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.dtos.UserDTO;
import ru.itis.psyhelp.models.Psychologist;
import ru.itis.psyhelp.services.PsychologistService;
import ru.itis.psyhelp.services.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class AdminServlet extends HttpServlet {

    private UserService userService;
    private PsychologistService psychologistService;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute("userService");
        psychologistService = (PsychologistService) getServletContext().getAttribute("psychologistService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        List<UserDTO> users = userService.findAll();
        List<Psychologist> psychologists = psychologistService.findAll();

        req.setAttribute("users", users);
        req.setAttribute("psychologists", psychologists);

        System.out.println("Users: " + users);
        System.out.println("Psychologists: " + psychologists);


        req.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(req, resp);

    }
}
