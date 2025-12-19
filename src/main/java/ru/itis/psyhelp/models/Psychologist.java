package ru.itis.psyhelp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Psychologist {
    private long id;
    private long userId;
    private String name;
    private String experience;
    private double cost;
    private boolean verified;
}
