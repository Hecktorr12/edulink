package com.edulink.edulink.repository;

import com.edulink.edulink.model.Course;
import com.edulink.edulink.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructor (User instructor);
}
