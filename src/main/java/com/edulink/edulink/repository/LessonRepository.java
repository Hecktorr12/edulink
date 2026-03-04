package com.edulink.edulink.repository;

import com.edulink.edulink.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByCourseModule_IdAndEnabledTrueOrderByOrderIndexAsc(Long moduleId);

    Optional<Lesson> findByIdAndEnabledTrue(Long id);
}
