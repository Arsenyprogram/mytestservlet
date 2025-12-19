package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.models.User;
import ru.itis.psyhelp.services.PostService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/posts/create")
public class CreatePostServlet extends HttpServlet {

    private PostService postService;

    @Override
    public void init() {
        this.postService = (PostService) getServletContext().getAttribute("postService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        req.setCharacterEncoding("UTF-8");

        User user = (User) req.getSession().getAttribute("user");
        String title = req.getParameter("title");
        String content = req.getParameter("content");

        postService.createPost(user.getId(), title, content);

        resp.setContentType("application/json");
        resp.getWriter().write("{\"status\":\"ok\"}");
    }
}

