package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.services.UserService;
import ru.itis.psyhelp.services.PsychologistService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/action")
public class AdminActionServlet extends HttpServlet {

    private UserService userService;
    private PsychologistService psychologistService;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute("userService");
        psychologistService = (PsychologistService) getServletContext().getAttribute("psychologistService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json");

        String action = req.getParameter("action");

        try {
            switch (action) {
                case "deleteUser":
                    long userId = Long.parseLong(req.getParameter("userId"));
                    userService.deleteUser(userId);
                    resp.getWriter().write("{\"status\":\"ok\"}");
                    break;

                case "verifyPsychologist":
                    long psychologistId = Long.parseLong(req.getParameter("psychologistId"));
                    psychologistService.verifyPsychologist(psychologistId);
                    resp.getWriter().write("{\"status\":\"ok\"}");
                    break;

                default:
                    resp.getWriter().write("{\"status\":\"error\", \"message\":\"Unknown action\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().write("{\"status\":\"error\", \"message\":\"" + e.getMessage() + "\"}");
        }
    }
}
