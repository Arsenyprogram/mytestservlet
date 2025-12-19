package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.models.Comment;
import ru.itis.psyhelp.models.Post;
import ru.itis.psyhelp.models.User;
import ru.itis.psyhelp.services.CommentService;
import ru.itis.psyhelp.services.PostService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/")
public class HomeServlet extends HttpServlet {

    private PostService postService;
    private CommentService commentService;

    @Override
    public void init() {
        this.postService = (PostService) getServletContext().getAttribute("postService");
        this.commentService = (CommentService) getServletContext().getAttribute("commentService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            req.setAttribute("user", user);
            List<Post> posts = postService.getAllPosts();
            req.setAttribute("posts", posts);
        }

        req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
    }
}
