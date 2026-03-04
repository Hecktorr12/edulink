package com.edulink.edulink.service;

import com.edulink.edulink.model.Course;
import com.edulink.edulink.model.CourseModule;
import com.edulink.edulink.model.User;
import com.edulink.edulink.repository.CourseModuleRepository;
import com.edulink.edulink.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseModuleService {

    @Autowired
    private CourseModuleRepository moduleRepository;

    @Autowired
    private CourseRepository courseRepository;

    public CourseModule createModule(Long courseId, CourseModule moduleData, User requester) {

        Course course = courseRepository.findByIdAndEnabledTrue(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found or disabled"));

        if (!course.getInstructor().getId().equals(requester.getId())) {
            throw new RuntimeException("Only the course instructor can add modules.");
        }

        moduleData.setCourse(course);

        return moduleRepository.save(moduleData);
    }

    public List<CourseModule> getModulesByCourse(Long courseId) {
        courseRepository.findByIdAndEnabledTrue(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found or disabled"));

        return moduleRepository
                .findByCourseIdAndEnabledTrueOrderByOrderIndexAsc(courseId);
    }

    public void deleteModule(Long moduleId, User requester) {

        CourseModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found"));

        if (!module.getCourse().getInstructor().getId().equals(requester.getId())) {
            throw new RuntimeException("Only the course instructor can delete modules.");
        }

        module.setEnabled(false);
        moduleRepository.save(module);
    }

    public void enableModule(Long moduleId) {

        CourseModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found"));

        module.setEnabled(true);
        moduleRepository.save(module);
    }
}
