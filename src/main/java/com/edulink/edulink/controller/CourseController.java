package com.edulink.edulink.controller;

import com.edulink.edulink.model.Course;
import com.edulink.edulink.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // INSTRUCTOR only
    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping
    public Course createCourse(@RequestBody Course course){
        return courseService.createCourse(course);
    }

    // Any authenticated user
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public Optional<Course> getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id);
    }

    // INSTRUCTOR only
    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course newCourseData){
        return courseService.updateCourse(id, newCourseData);
    }

    // INSTRUCTOR only
    @PreAuthorize("hasRole('INSTRUCTOR')")
    @DeleteMapping("/{id}")
    public String deleteSource(@PathVariable Long id){
        courseService.deleteCourse(id);
        return "Course deleted successfully";
    }

    // ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{courseId}/assign-instructor/{instructorId}")
    public Course assignInstructor(@PathVariable Long courseId, @PathVariable Long instructorId){
        return courseService.assignInstructor(courseId, instructorId);
    }

    // STUDENT only
    @PreAuthorize("hasRole('STUDENT')")
    @PutMapping("/{courseId}/enroll/{studentId}")
    public Course enrollStudent(@PathVariable Long courseId, @PathVariable Long studentId){
        return courseService.enrollStudent(courseId, studentId);
    }
}
