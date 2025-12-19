package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.models.User;
import ru.itis.psyhelp.services.CommentService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/comments/add")
public class AddCommentServlet extends HttpServlet {

    private CommentService commentService;

    @Override
    public void init() {
        this.commentService = (CommentService) getServletContext().getAttribute("commentService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json");

        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.getWriter().write("{\"status\":\"error\",\"message\":\"Не авторизован\"}");
            return;
        }

        try {
            long postId = Long.parseLong(req.getParameter("postId"));
            String content = req.getParameter("content");

            commentService.addComment(user.getId(), postId, content);

            resp.getWriter().write("{\"status\":\"ok\"}");
        } catch (Exception e) {
            resp.getWriter().write("{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}");
        }
    }
}
