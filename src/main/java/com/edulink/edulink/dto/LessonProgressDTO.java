package com.edulink.edulink.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LessonProgressDTO {
    private Long lessonId;
    private Long userId;
    private Boolean completed;
    private LocalDateTime completedAt;
}
