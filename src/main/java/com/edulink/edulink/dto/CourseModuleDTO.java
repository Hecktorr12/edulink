package com.edulink.edulink.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseModuleDTO {
    private Long id;
    private String title;
    private Integer orderIndex;
    private List<LessonDTO> lessons;
}
