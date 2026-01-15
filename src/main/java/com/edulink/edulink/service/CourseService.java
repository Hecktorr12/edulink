package com.edulink.edulink.service;

import com.edulink.edulink.model.Course;
import com.edulink.edulink.model.User;
import com.edulink.edulink.repository.CourseRepository;
import com.edulink.edulink.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    public Course createCourse(Course course){
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id){
        return courseRepository.findById(id);
    }

    public Course updateCourse(Long courseId, Course newCourseData, User requester) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // If not Admin & not Instructor-owner → reject
        if (!isOwnerOrAdmin(course, requester)) {
            throw new AccessDeniedException("You are not allowed to update this course.");
        }

        course.setTitle(newCourseData.getTitle());
        course.setDescription(newCourseData.getDescription());
        course.setThumbnail(newCourseData.getThumbnail());

        return courseRepository.save(course);
    }

    public void deleteCourse(Long courseId, User requester) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (!isOwnerOrAdmin(course, requester)) {
            throw new AccessDeniedException("You are not allowed to delete this course.");
        }

        courseRepository.delete(course);
    }

    public Course assignInstructor(Long courseId, Long instructorId){
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        User instructor = userRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        course.setInstructor(instructor);
        return courseRepository.save(course);
    }

    public Course enrollStudent(Long courseId, Long studentId){
        Course course = courseRepository.findById(courseId)
                .orElseThrow(()-> new RuntimeException("Course not found"));
        User student = userRepository.findById(studentId)
                .orElseThrow(()-> new RuntimeException("Student not found"));

        course.getStudents().add(student);
        return courseRepository.save(course);
    }


    private boolean isOwnerOrAdmin(Course course, User requester) {
        boolean isAdmin = requester.getRole().name().equals("ADMIN");

        boolean isOwner = course.getInstructor() != null &&
                course.getInstructor().getEmail().equals(requester.getEmail());

        return isAdmin || isOwner;
    }
}
