package com.edulink.edulink.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "quizzes")
public class Quiz extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToOne
    @JoinColumn(name = "lesson_id", nullable = false, unique = true)
    private Lesson lesson;
}
