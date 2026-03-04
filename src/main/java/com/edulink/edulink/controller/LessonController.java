package com.edulink.edulink.controller;

import com.edulink.edulink.dto.LessonDTO;
import com.edulink.edulink.dto.Mapper;
import com.edulink.edulink.model.Lesson;
import com.edulink.edulink.model.User;
import com.edulink.edulink.service.AuthService;
import com.edulink.edulink.service.LessonService;
import com.edulink.edulink.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    @Autowired
    private LessonService lessonService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;


    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/{moduleId}")
    public LessonDTO createLesson(@PathVariable Long moduleId,
                                  @Valid @RequestBody Lesson lessonData) {
        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email).get();

        Lesson saved = lessonService.createLesson(moduleId, lessonData, requester);
        return Mapper.toLessonDTO(saved);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/module/{moduleId}")
    public List<LessonDTO> getLessonsByModule(@PathVariable Long moduleId) {
        return lessonService.getLessonsByModule(moduleId)
                .stream()
                .map(Mapper::toLessonDTO)
                .collect(Collectors.toList());
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PutMapping("/{lessonId}")
    public LessonDTO updateLesson(@PathVariable Long lessonId,
                                  @Valid @RequestBody Lesson data) {
        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email).get();

        Lesson updated = lessonService.updateLesson(lessonId, data, requester);
        return Mapper.toLessonDTO(updated);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PatchMapping("/{lessonId}/disable")
    public String disableLesson(@PathVariable Long lessonId) {

        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email).get();

        lessonService.deleteLesson(lessonId, requester);

        return "Lesson disabled successfully";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{lessonId}/enable")
    public String enableLesson(@PathVariable Long lessonId) {

        lessonService.enableLesson(lessonId);
        return "Lesson enabled successfully";
    }
}
