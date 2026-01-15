package com.edulink.edulink.dto;

import com.edulink.edulink.model.Course;
import com.edulink.edulink.model.User;

import java.util.Set;
import java.util.stream.Collectors;

public class Mapper {

    public static UserDTO toUserDTO(User user) {
        if (user == null) return null;
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }

    public static CourseDTO toCourseDTO(Course course) {
        if (course == null) return null;
        Set<UserDTO> students = course.getStudents()
                .stream()
                .map(Mapper::toUserDTO)
                .collect(Collectors.toSet());

        return new CourseDTO(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getThumbnail(),
                toUserDTO(course.getInstructor()),
                students
        );
    }
}
