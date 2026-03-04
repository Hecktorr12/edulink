package com.edulink.edulink.service;

import com.edulink.edulink.enums.Role;
import com.edulink.edulink.model.Lesson;
import com.edulink.edulink.model.LessonComment;
import com.edulink.edulink.model.User;
import com.edulink.edulink.repository.LessonCommentRepository;
import com.edulink.edulink.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LessonCommentService {

    @Autowired
    private LessonCommentRepository lessonCommentRepository;


    @Autowired
    private LessonRepository lessonRepository;

    public LessonComment addComment(Long lessonId, String content, User user) {
        Lesson lesson = lessonRepository.findByIdAndEnabledTrue(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found or disabled"));

        if (!user.isEnabled()) {
            throw new RuntimeException("Disabled users cannot comment.");
        }

        LessonComment comment = new LessonComment();
        comment.setLesson(lesson);
        comment.setUser(user);
        comment.setContent(content);

        return lessonCommentRepository.save(comment);
    }

    public List<LessonComment> getComments(Long lessonId) {
        lessonRepository.findByIdAndEnabledTrue(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found or disabled"));

        return lessonCommentRepository
                .findByLesson_IdAndEnabledTrueOrderByCreatedAtAsc(lessonId);
    }

    public void disableComment(Long commentId, User requester) {

        LessonComment comment = lessonCommentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        boolean isOwner = comment.getUser().getId().equals(requester.getId());
        boolean isAdmin = requester.getRole() == Role.ROLE_ADMIN;

        if (!isOwner && !isAdmin) {
            throw new RuntimeException("Not allowed to delete this comment.");
        }

        comment.setEnabled(false);
        lessonCommentRepository.save(comment);
    }
}
