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
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@WebServlet("/appointments")
public class UserAppointmentsServlet extends HttpServlet {

    private AppointmentService appointmentService;
    private PsychologistService psychologistService;

    @Override
    public void init() {
        appointmentService = (AppointmentService) getServletContext().getAttribute("appointmentService");
        psychologistService = (PsychologistService) getServletContext().getAttribute("psychologistService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();


        User user = (User) session.getAttribute("user");
        List<Appointment> appointments = appointmentService.getByClientId(user.getId());

        Map<Long, Psychologist> psychologistsMap = psychologistService.findAll()
                .stream()
                .collect(Collectors.toMap(Psychologist::getId, p -> p));

        req.setAttribute("appointments", appointments);
        req.setAttribute("psychologistsMap", psychologistsMap);

        req.getRequestDispatcher("/WEB-INF/views/appointments/list.jsp").forward(req, resp);
    }
}
