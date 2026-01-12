package com.edulink.edulink.service;

import com.edulink.edulink.model.Course;
import com.edulink.edulink.model.User;
import com.edulink.edulink.repository.CourseRepository;
import com.edulink.edulink.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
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

    public Course updateCourse(Long id, Course newCourseData){
        return courseRepository.findById(id).map(course -> {
            course.setTitle(newCourseData.getTitle());
            course.setDescription(newCourseData.getDescription());
            course.setThumbnail(newCourseData.getThumbnail());
            return courseRepository.save(course);
        }).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public void deleteCourse(Long id){
        courseRepository.deleteById(id);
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

}
