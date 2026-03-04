package com.edulink.edulink.repository;

import com.edulink.edulink.model.Course;
import com.edulink.edulink.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByInstructor(User instructor);

    List<Course> findByEnabledTrue();

    Optional<Course> findByIdAndEnabledTrue(Long id);
}
