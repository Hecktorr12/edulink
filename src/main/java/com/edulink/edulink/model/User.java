package com.edulink.edulink.model;

import com.edulink.edulink.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToMany(mappedBy = "students")
    @JsonIgnore
    private Set<Course> enrolledCourses = new HashSet<>();

    @OneToMany(mappedBy = "instructor")
    @JsonIgnore
    private Set<Course> instructorCourses = new HashSet<>();
}
