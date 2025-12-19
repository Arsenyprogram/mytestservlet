package ru.itis.psyhelp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    private long id;
    private long userId;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}
