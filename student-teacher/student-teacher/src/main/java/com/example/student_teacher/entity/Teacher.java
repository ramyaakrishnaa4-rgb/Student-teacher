package com.example.student_teacher.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Table(name = "teachers")
@Data
public class Teacher {

    @Id
    @Column(name="teacher_id")
    private Integer teacherId;

    @Column(name="teacher_name")
    private String teacherName;

    @Column(name="department")
    private String department;

    @OneToMany
    @JoinColumn(name = "teacher_id") // foreign key in students table
    private Set<Student> students;
}