package com.edulink.edulink.repository;

import com.edulink.edulink.model.LessonProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LessonProgressRepository extends JpaRepository<LessonProgress, Long> {

    Optional<LessonProgress> findByUser_IdAndLesson_IdAndEnabledTrue(Long userId, Long lessonId);

    List<LessonProgress> findByUser_IdAndEnabledTrue(Long userId);

    List<LessonProgress> findByLesson_IdAndEnabledTrue(Long lessonId);

    Optional<LessonProgress> findByIdAndEnabledTrue(Long id);
}
