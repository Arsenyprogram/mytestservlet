package ru.itis.psyhelp.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    private long id;
    private long postId;
    private long userId;
    private String content;
    private LocalDateTime createdAt;
}
