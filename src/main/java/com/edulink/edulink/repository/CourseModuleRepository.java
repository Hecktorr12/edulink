package com.edulink.edulink.repository;

import com.edulink.edulink.model.CourseModule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseModuleRepository extends JpaRepository<CourseModule, Long> {

    List<CourseModule> findByCourseIdAndEnabledTrueOrderByOrderIndexAsc(Long courseId);

    Optional<CourseModule> findByIdAndEnabledTrue(Long id);
}
