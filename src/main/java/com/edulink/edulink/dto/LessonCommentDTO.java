package com.edulink.edulink.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LessonCommentDTO {

    private Long id;
    private Long lessonId;
    private Long userId;
    private String userName;
    private String content;

}
