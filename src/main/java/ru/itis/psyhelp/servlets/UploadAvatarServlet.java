package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.daos.UserDao;
import ru.itis.psyhelp.models.User;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.util.Map;

@WebServlet("/upload-avatar")
@MultipartConfig(
        fileSizeThreshold = 1024*1024,
        maxFileSize = 5*1024*1024,
        maxRequestSize = 6*1024*1024
)
public class UploadAvatarServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "D:/psyhelp-uploads";

    private UserDao userDao;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void init() throws ServletException {
        this.userDao = (UserDao) getServletContext().getAttribute("userDao");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json;charset=UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            objectMapper.writeValue(resp.getWriter(), Map.of("success", false, "message", "Не авторизован"));
            return;
        }

        User user = (User) session.getAttribute("user");
        Part filePart = req.getPart("avatar");

        if (filePart == null || filePart.getSize() == 0) {
            objectMapper.writeValue(resp.getWriter(), Map.of("success", false, "message", "Файл не выбран"));
            return;
        }

        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String fileName = user.getId() + "_" + filePart.getSubmittedFileName();
        File file = new File(uploadDir, fileName);
        filePart.write(file.getAbsolutePath());

        user.setAvatarPath("/uploads/" + fileName);
        userDao.update(user);
        session.setAttribute("user", user);

        objectMapper.writeValue(resp.getWriter(),
                Map.of("success", true, "avatarPath", req.getContextPath() + user.getAvatarPath()));
    }
}
