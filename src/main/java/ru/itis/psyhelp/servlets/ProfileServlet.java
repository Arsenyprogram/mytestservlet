package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");

        req.setAttribute("user", user);

        req.getRequestDispatcher("/WEB-INF/views/users/profile.jsp")
                .forward(req, resp);
    }
}
