package com.edulink.edulink.service;

import com.edulink.edulink.model.CourseModule;
import com.edulink.edulink.model.Lesson;
import com.edulink.edulink.model.User;
import com.edulink.edulink.repository.CourseModuleRepository;
import com.edulink.edulink.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonService {

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private CourseModuleRepository courseModuleRepository;

    public Lesson createLesson(Long moduleId, Lesson lessonData, User requester) {
        CourseModule module = courseModuleRepository.findByIdAndEnabledTrue(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found or disabled"));

        if (!module.getCourse().getInstructor().getId().equals(requester.getId())) {
            throw new RuntimeException("Only the course instructor can add lessons.");
        }

        lessonData.setCourseModule(module);
        return lessonRepository.save(lessonData);
    }

    public List<Lesson> getLessonsByModule(Long moduleId) {

        courseModuleRepository.findByIdAndEnabledTrue(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found or disabled"));

        return lessonRepository
                .findByCourseModule_IdAndEnabledTrueOrderByOrderIndexAsc(moduleId);
    }

    public void deleteLesson(Long lessonId, User requester) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        if (!lesson.getCourseModule().getCourse().getInstructor().getId().equals(requester.getId())) {
            throw new RuntimeException("Only the course instructor can delete lessons.");
        }

        lesson.setEnabled(false);
        lessonRepository.save(lesson);
    }

    public Lesson updateLesson(Long lessonId, Lesson data, User requester) {
        Lesson lesson = lessonRepository.findByIdAndEnabledTrue(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found or disabled"));

        if (!lesson.getCourseModule().getCourse().getInstructor().getId().equals(requester.getId())) {
            throw new RuntimeException("Only the course instructor can update lessons.");
        }

        lesson.setTitle(data.getTitle());
        lesson.setContent(data.getContent());
        lesson.setVideoUrl(data.getVideoUrl());
        lesson.setOrderIndex(data.getOrderIndex());

        return lessonRepository.save(lesson);
    }

    public void enableLesson(Long lessonId) {

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        lesson.setEnabled(true);
        lessonRepository.save(lesson);
    }
}
