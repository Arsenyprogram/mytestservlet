package ru.itis.psyhelp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    private long id;
    private long userId;
    private long psychologistId;
    private LocalDateTime dateTime;
    private String status;
}
