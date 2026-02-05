package com.example.student_teacher.controller;

import com.example.student_teacher.entity.Student;
import com.example.student_teacher.entity.Teacher;
import com.example.student_teacher.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping("/{department}/students")
    public List<Student> getStudents(@PathVariable String department) {
        return teacherService.getStudentsByDepartment(department);
    }

    @GetMapping("/{department}/average")
    public Double getAverage(@PathVariable String department) {
        return teacherService.getAverageMark(department);
    }

    @PostMapping
    public Teacher createTeacher(@RequestBody Teacher teacher) {
        return teacherService.saveTeacher(teacher);
    }
}