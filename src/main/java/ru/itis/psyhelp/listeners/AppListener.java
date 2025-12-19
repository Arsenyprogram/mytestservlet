package ru.itis.psyhelp.listeners;

import ru.itis.psyhelp.daos.*;
import ru.itis.psyhelp.daos.impl.*;
import ru.itis.psyhelp.services.*;
import ru.itis.psyhelp.services.impl.*;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.DriverManager;

@WebListener
public class AppListener implements ServletContextListener {

    private Connection connection;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            Class.forName("org.postgresql.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/Elina",
                    "postgres",
                    "t5r4e3w2q1"
            );
            UserDao userDao = new UserDaoJdbcImpl(connection);
            PsychologistsDao psychologistsDao = new PsychologistsDaoJdbcImpl(connection);
            AppointmentDao appointmentDao = new AppointmentDaoJdbcImpl(connection);
            PostsDao postsDao = new PostsDaoJdbcImpl(connection);
            CommentsDao commentsDao = new CommentsDaoJdbcImpl(connection);

            UserService userService = new UserServiceImpl(userDao);
            PsychologistService psychologistService = new PsychologistServiceImpl(psychologistsDao);
            AppointmentService appointmentService = new AppointmentServiceImpl(appointmentDao);
            PostService postService = new PostServiceImpl(postsDao);
            CommentService commentService = new CommentServiceImpl(commentsDao);

            ServletContext context = sce.getServletContext();
            context.setAttribute("connection", connection);

            context.setAttribute("userDao", userDao);
            context.setAttribute("psychologistsDao", psychologistsDao);
            context.setAttribute("appointmentDao", appointmentDao);
            context.setAttribute("postsDao", postsDao);
            context.setAttribute("commentsDao", commentsDao);

            context.setAttribute("userService", userService);
            context.setAttribute("psychologistService", psychologistService);
            context.setAttribute("appointmentService", appointmentService);
            context.setAttribute("postService", postService);
            context.setAttribute("commentService", commentService);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка инициализации Listener");
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            if (connection != null) {
                connection.close();
                System.out.println("Connection closed");
            }
        } catch (Exception ignored) {}
    }
}
