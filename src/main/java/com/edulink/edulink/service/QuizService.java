package com.edulink.edulink.service;

import com.edulink.edulink.model.Lesson;
import com.edulink.edulink.model.Quiz;
import com.edulink.edulink.repository.LessonRepository;
import com.edulink.edulink.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private LessonRepository lessonRepository;

    public Quiz getQuizByLesson(Long lessonId) {
        return quizRepository.findByLesson_IdAndEnabledTrue(lessonId)
                .orElseThrow(() -> new RuntimeException("Quiz not found or disabled"));
    }

    public Quiz createQuiz(Long lessonId, Quiz quizData) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        if (quizRepository.findByLesson_IdAndEnabledTrue(lessonId).isPresent()) {
            throw new RuntimeException("Quiz already exists for this lesson");
        }

        quizData.setLesson(lesson);
        return quizRepository.save(quizData);
    }

    public void disableQuiz(Long quizId) {

        Quiz quiz = quizRepository.findByIdAndEnabledTrue(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        quiz.setEnabled(false);
        quizRepository.save(quiz);
    }
}
