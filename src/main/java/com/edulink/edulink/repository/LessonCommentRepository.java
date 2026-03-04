package com.edulink.edulink.repository;

import com.edulink.edulink.model.LessonComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LessonCommentRepository extends JpaRepository<LessonComment, Long> {

    List<LessonComment> findByLesson_IdAndEnabledTrueOrderByCreatedAtAsc(Long lessonId);

    Optional<LessonComment> findByIdAndEnabledTrue(Long id);
}
