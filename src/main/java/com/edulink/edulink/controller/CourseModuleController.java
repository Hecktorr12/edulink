package com.edulink.edulink.controller;

import com.edulink.edulink.dto.CourseModuleDTO;
import com.edulink.edulink.dto.Mapper;
import com.edulink.edulink.model.CourseModule;
import com.edulink.edulink.model.User;
import com.edulink.edulink.service.AuthService;
import com.edulink.edulink.service.CourseModuleService;
import com.edulink.edulink.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/modules")
public class CourseModuleController {

    @Autowired
    private CourseModuleService courseModuleService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;


    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/{courseId}")
    public CourseModuleDTO createModule(
            @PathVariable Long courseId,
            @Valid @RequestBody CourseModule moduleData
    ) {

        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email).get();

        CourseModule saved = courseModuleService.createModule(courseId, moduleData, requester);

        return Mapper.toCourseModuleDTO(saved);
    }


    @PreAuthorize("isAuthenticated()")
    @GetMapping("/course/{courseId}")
    public List<CourseModuleDTO> getModulesByCourse(@PathVariable Long courseId) {

        return courseModuleService.getModulesByCourse(courseId)
                .stream()
                .map(Mapper::toCourseModuleDTO)
                .collect(Collectors.toList());
    }


    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PatchMapping("/{moduleId}/disable")
    public String disableModule(@PathVariable Long moduleId) {

        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email).get();

        courseModuleService.deleteModule(moduleId, requester);

        return "Module disabled successfully";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{moduleId}/enable")
    public String enableModule(@PathVariable Long moduleId) {

        courseModuleService.enableModule(moduleId);
        return "Module enabled successfully";
    }
}
