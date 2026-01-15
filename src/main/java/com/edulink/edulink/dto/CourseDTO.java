package com.edulink.edulink.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 3, message = "Title must be at least 3 characters")
    private String title;

    @Size(min = 10, message = "Description must be at least 10 characters")
    private String description;
    private String thumbnail;
    private UserDTO instructor;
    private Set<UserDTO> students;

    public <R> CourseDTO(Long id, String title, String description, String s, R r) {
    }
}
