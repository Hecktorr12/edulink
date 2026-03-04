package com.edulink.edulink.repository;

import com.edulink.edulink.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Optional<Quiz> findByLesson_IdAndEnabledTrue(Long lessonId);

    Optional<Quiz> findByIdAndEnabledTrue(Long id);
}
