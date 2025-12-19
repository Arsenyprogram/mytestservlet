package ru.itis.psyhelp.servlets;

import ru.itis.psyhelp.models.Appointment;
import ru.itis.psyhelp.models.User;
import ru.itis.psyhelp.services.AppointmentService;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/appointments/cancel")
public class CancelAppointmentServlet extends HttpServlet {

    private AppointmentService appointmentService;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void init() {
        appointmentService = (AppointmentService) getServletContext().getAttribute("appointmentService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            objectMapper.writeValue(resp.getWriter(),
                    Map.of("success", false, "message", "Не авторизован"));
            return;
        }

        User user = (User) session.getAttribute("user");
        long appointmentId;
        try {
            appointmentId = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            objectMapper.writeValue(resp.getWriter(),
                    Map.of("success", false, "message", "Неверный ID записи"));
            return;
        }

        List<Appointment> appointments = appointmentService.getByClientId(user.getId());
        Appointment appointment = appointments.stream()
                .filter(a -> a.getId() == appointmentId)
                .findFirst()
                .orElse(null);

        if (appointment != null) {
            appointment.setStatus("Отменена");
            appointmentService.update(appointment);
            objectMapper.writeValue(resp.getWriter(), Map.of("success", true));
        } else {
            objectMapper.writeValue(resp.getWriter(),
                    Map.of("success", false, "message", "Запись не найдена"));
        }
    }
}
