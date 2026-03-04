package com.edulink.edulink.dto;

import com.edulink.edulink.model.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Mapper {

    public static UserDTO toUserDTO(User user) {
        if (user == null) return null;
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }

    public static CourseDTO toCourseDTO(Course course) {
        if (course == null) return null;
        Set<UserDTO> students = course.getStudents()
                .stream()
                .map(Mapper::toUserDTO)
                .collect(Collectors.toSet());

        return new CourseDTO(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getThumbnail(),
                toUserDTO(course.getInstructor()),
                students
        );
    }

    public static CourseModuleDTO toCourseModuleDTO(CourseModule module) {
        if (module == null) return null;

        List<LessonDTO> lessonDTOs = module.getLessons()
                .stream()
                .map(Mapper::toLessonDTO)
                .toList();

        return new CourseModuleDTO(
                module.getId(),
                module.getTitle(),
                module.getOrderIndex(),
                lessonDTOs
        );
    }


    public static LessonDTO toLessonDTO(Lesson lesson) {
        if (lesson == null) return null;

        return new LessonDTO(
                lesson.getId(),
                lesson.getTitle(),
                lesson.getContent(),
                lesson.getVideoUrl(),
                lesson.getOrderIndex()
        );
    }

    public static List<LessonDTO> toLessonDTOList(List<Lesson> lessons) {
        return lessons.stream()
                .map(Mapper::toLessonDTO)
                .collect(Collectors.toList());
    }

    public static List<CourseModuleDTO> toModuleDTOList(List<CourseModule> modules) {
        return modules.stream()
                .map(Mapper::toCourseModuleDTO)
                .collect(Collectors.toList());
    }

    public static LessonProgressDTO toLessonProgressDTO(LessonProgress progress) {
        if (progress == null) return null;

        return new LessonProgressDTO(
                progress.getLesson().getId(),
                progress.getUser().getId(),
                progress.getCompleted(),
                progress.getCompletedAt()
        );
    }

    public static List<LessonProgressDTO> toLessonProgressDTOList(List<LessonProgress> progressList) {
        return progressList.stream()
                .map(Mapper::toLessonProgressDTO)
                .collect(Collectors.toList());
    }


    public static QuizDTO toQuizDTO(Quiz quiz) {
        if (quiz == null) return null;

        return new QuizDTO(
                quiz.getId(),
                quiz.getTitle(),
                quiz.getLesson().getId()
        );
    }

    public static LessonCommentDTO toLessonCommentDTO(LessonComment comment) {
        if (comment == null) return null;

        return new LessonCommentDTO(
                comment.getId(),
                comment.getLesson().getId(),
                comment.getUser().getId(),
                comment.getUser().getName(),
                comment.getContent()
        );
    }

    public static List<LessonCommentDTO> toLessonCommentDTOList(List<LessonComment> comments) {
        return comments.stream()
                .map(Mapper::toLessonCommentDTO)
                .collect(Collectors.toList());
    }





}
