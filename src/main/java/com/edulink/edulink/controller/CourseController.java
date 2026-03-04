package com.edulink.edulink.controller;

import com.edulink.edulink.dto.CourseDTO;
import com.edulink.edulink.dto.UserDTO;
import com.edulink.edulink.model.Course;
import com.edulink.edulink.model.User;
import com.edulink.edulink.service.AuthService;
import com.edulink.edulink.service.CourseService;
import com.edulink.edulink.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    private CourseDTO convertToDTO(Course course) {

        User instructor = course.getInstructor();
        UserDTO instructorDTO = null;
        if (instructor != null) {
            instructorDTO = new UserDTO(
                    instructor.getId(),
                    instructor.getName(),
                    instructor.getEmail(),
                    instructor.getRole()
            );
        }

        Set<UserDTO> studentDTOs = course.getStudents().stream()
                .map(s -> new UserDTO(
                        s.getId(),
                        s.getName(),
                        s.getEmail(),
                        s.getRole()
                ))
                .collect(Collectors.toSet());

        // Return final course DTO
        return new CourseDTO(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getThumbnail(),
                instructorDTO,
                studentDTOs
        );
    }



    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping
    public CourseDTO createCourse(@Valid @RequestBody Course course){
        Course saved = courseService.createCourse(course);
        return convertToDTO(saved);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<CourseDTO> getAllCourses(){
        return courseService.getAllCourses()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public Optional<CourseDTO> getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id).map(this::convertToDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public CourseDTO updateCourse(@Valid @PathVariable Long id, @RequestBody Course data) {

        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email).get();

        Course updated = courseService.updateCourse(id, data, requester);

        return convertToDTO(updated);
    }

    @PatchMapping("/{id}/disable")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String disableCourse(@PathVariable Long id) {

        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email).get();

        courseService.deleteCourse(id, requester);
        return "Course disabled successfully";
    }

    @PatchMapping("/{id}/enable")
    @PreAuthorize("hasRole('ADMIN')")
    public String enableCourse(@PathVariable Long id) {

        courseService.enableCourse(id);
        return "Course enabled successfully";
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{courseId}/assign-instructor/{instructorId}")
    public CourseDTO assignInstructor(@PathVariable Long courseId, @PathVariable Long instructorId){
        Course updated = courseService.assignInstructor(courseId, instructorId);
        return convertToDTO(updated);
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PutMapping("/{courseId}/enroll/{studentId}")
    public CourseDTO enrollStudent(@PathVariable Long courseId, @PathVariable Long studentId) {

        String requesterEmail = authService.getLoggedInEmail();
        User user = userService.getUserById(studentId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getEmail().equals(requesterEmail)) {
            throw new RuntimeException("Students can only enroll themselves.");
        }

        Course updated = courseService.enrollStudent(courseId, studentId);
        return convertToDTO(updated);
    }
}
