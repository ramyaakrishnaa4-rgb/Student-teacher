package com.example.student_teacher.repository;

import com.example.student_teacher.entity.Student;
import com.example.student_teacher.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    @Query("SELECT s FROM Teacher t JOIN t.students s WHERE t.department = :department")
    List<Student> findStudentsByDepartment(@Param("department") String department);

    @Query("SELECT AVG(s.mark) FROM Teacher t JOIN t.students s WHERE t.department = :department")
    Double findAverageMarkByDepartment(@Param("department") String department);
}