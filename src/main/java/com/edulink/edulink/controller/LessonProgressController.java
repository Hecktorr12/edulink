package com.edulink.edulink.controller;

import com.edulink.edulink.dto.LessonProgressDTO;
import com.edulink.edulink.dto.Mapper;
import com.edulink.edulink.model.LessonProgress;
import com.edulink.edulink.model.User;
import com.edulink.edulink.service.AuthService;
import com.edulink.edulink.service.LessonProgressService;
import com.edulink.edulink.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/progress")
public class LessonProgressController {

    @Autowired
    private LessonProgressService progressService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/lessons/{lessonId}/complete")
    public LessonProgressDTO completeLesson(@PathVariable Long lessonId) {

        String email = authService.getLoggedInEmail();
        User user = userService.getUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LessonProgress progress = progressService.completeLesson(lessonId, user);

        return Mapper.toLessonProgressDTO(progress);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/users/{userId}")
    public List<LessonProgressDTO> getUserProgress(@PathVariable Long userId) {

        return progressService.getUserProgress(userId)
                .stream()
                .map(Mapper::toLessonProgressDTO)
                .collect(Collectors.toList());
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @GetMapping("/lessons/{lessonId}")
    public List<LessonProgressDTO> getLessonProgress(@PathVariable Long lessonId) {

        return progressService.getLessonProgress(lessonId)
                .stream()
                .map(Mapper::toLessonProgressDTO)
                .collect(Collectors.toList());
    }
}
