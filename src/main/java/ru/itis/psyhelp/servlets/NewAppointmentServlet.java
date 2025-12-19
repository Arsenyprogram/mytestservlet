package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.models.Appointment;
import ru.itis.psyhelp.models.User;
import ru.itis.psyhelp.services.AppointmentService;
import ru.itis.psyhelp.services.PsychologistService;
import ru.itis.psyhelp.models.Psychologist;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/appointments/new")
public class NewAppointmentServlet extends HttpServlet {

    private AppointmentService appointmentService;
    private PsychologistService psychologistService;

    @Override
    public void init() {
        appointmentService = (AppointmentService) getServletContext().getAttribute("appointmentService");
        psychologistService = (PsychologistService) getServletContext().getAttribute("psychologistService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("psychologists", psychologistService.findAll());
        req.getRequestDispatcher("/WEB-INF/views/appointments/new.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        long psychologistId = Long.parseLong(req.getParameter("psychologistId"));
        LocalDateTime dateTime = LocalDateTime.parse(req.getParameter("dateTime"));

        Appointment appointment = new Appointment();
        appointment.setUserId(user.getId());
        appointment.setPsychologistId(psychologistId);
        appointment.setDateTime(dateTime);
        appointmentService.create(appointment);

        resp.sendRedirect("/appointments");
    }
}
