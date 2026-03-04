package com.edulink.edulink.service;

import com.edulink.edulink.model.Lesson;
import com.edulink.edulink.model.LessonProgress;
import com.edulink.edulink.model.User;
import com.edulink.edulink.repository.LessonProgressRepository;
import com.edulink.edulink.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LessonProgressService {

    @Autowired
    private LessonProgressRepository progressRepository;

    @Autowired
    private LessonRepository lessonRepository;

    public LessonProgress completeLesson(Long lessonId, User user) {
        Lesson lesson = lessonRepository.findByIdAndEnabledTrue(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found or disabled"));

        if (!user.isEnabled()) {
            throw new RuntimeException("Disabled users cannot complete lessons.");
        }

        LessonProgress progress = progressRepository
                .findByUser_IdAndLesson_IdAndEnabledTrue(user.getId(), lessonId)
                .orElse(new LessonProgress());

        progress.setLesson(lesson);
        progress.setUser(user);
        progress.setCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());

        return progressRepository.save(progress);
    }

    public List<LessonProgress> getUserProgress(Long userId) {
        return progressRepository.findByUser_IdAndEnabledTrue(userId);
    }

    public List<LessonProgress> getLessonProgress(Long lessonId) {
        return progressRepository.findByLesson_IdAndEnabledTrue(lessonId);
    }

    public void disableProgress(Long progressId) {

        LessonProgress progress = progressRepository.findById(progressId)
                .orElseThrow(() -> new RuntimeException("Progress not found"));

        progress.setEnabled(false);
        progressRepository.save(progress);
    }
}
