package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.dtos.UserLoginDTO;
import ru.itis.psyhelp.models.User;
import ru.itis.psyhelp.services.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/users/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserLoginDTO loginDTO = new UserLoginDTO(email, password);

        try {
            User user = userService.login(loginDTO);

            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            resp.sendRedirect("/");

        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/users/login.jsp").forward(req, resp);
        }
    }
}
