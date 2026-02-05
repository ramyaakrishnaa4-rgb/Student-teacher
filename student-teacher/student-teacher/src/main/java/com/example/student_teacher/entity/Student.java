package com.example.student_teacher.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "students")
@Data
public class Student {

    @Id
    @Column(name="roll_number")
    private int rollNumber;

    @Column(name="student_name")
    private String studentName;

    @Column(name="email")
    private String email;

    @Column(name="mark")
    private BigDecimal mark;
}