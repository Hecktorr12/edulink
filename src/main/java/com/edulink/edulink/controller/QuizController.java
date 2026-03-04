package com.edulink.edulink.controller;

import com.edulink.edulink.dto.Mapper;
import com.edulink.edulink.dto.QuizDTO;
import com.edulink.edulink.model.Quiz;
import com.edulink.edulink.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/lesson/{lessonId}")
    public QuizDTO createQuiz(@PathVariable Long lessonId,
                              @RequestBody Quiz quizData) {

        Quiz saved = quizService.createQuiz(lessonId, quizData);
        return Mapper.toQuizDTO(saved);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/lesson/{lessonId}")
    public QuizDTO getQuizByLesson(@PathVariable Long lessonId) {

        Quiz quiz = quizService.getQuizByLesson(lessonId);
        return Mapper.toQuizDTO(quiz);
    }

    @PatchMapping("/{quizId}/disable")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String disableQuiz(@PathVariable Long quizId) {
        quizService.disableQuiz(quizId);
        return "Quiz disabled successfully";
    }
}
