package com.edulink.edulink.controller;

import com.edulink.edulink.dto.LessonCommentDTO;
import com.edulink.edulink.dto.Mapper;
import com.edulink.edulink.model.User;
import com.edulink.edulink.service.AuthService;
import com.edulink.edulink.service.LessonCommentService;
import com.edulink.edulink.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
public class LessonCommentController {

    @Autowired
    private LessonCommentService lessonCommentService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/{lessonId}/comments")
    public LessonCommentDTO addComment(@PathVariable Long lessonId,
                                       @RequestBody String content) {

        String email = authService.getLoggedInEmail();
        User user = userService.getUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return Mapper.toLessonCommentDTO(
                lessonCommentService.addComment(lessonId, content, user)
        );
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{lessonId}/comments")
    public List<LessonCommentDTO> getComments(@PathVariable Long lessonId) {

        return Mapper.toLessonCommentDTOList(
                lessonCommentService.getComments(lessonId)
        );
    }

    @PatchMapping("/comments/{commentId}/disable")
    @PreAuthorize("isAuthenticated()")
    public String disableComment(@PathVariable Long commentId) {

        String email = authService.getLoggedInEmail();
        User requester = userService.getUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        lessonCommentService.disableComment(commentId, requester);

        return "Comment disabled successfully";
    }
}
