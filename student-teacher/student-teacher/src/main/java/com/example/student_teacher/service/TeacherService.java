package com.example.student_teacher.service;

import com.example.student_teacher.entity.Student;
import com.example.student_teacher.entity.Teacher;
import com.example.student_teacher.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    public List<Student> getStudentsByDepartment(String department) {
        return teacherRepository.findStudentsByDepartment(department);
    }

    public Double getAverageMark(String department) {
        return teacherRepository.findAverageMarkByDepartment(department);
    }

    public Teacher saveTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }
}