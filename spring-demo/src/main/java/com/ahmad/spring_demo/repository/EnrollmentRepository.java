package com.ahmad.spring_demo.repository;


import com.ahmad.spring_demo.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
    List<Enrollment> findByStudent_Id(int studentId);
    List<Enrollment> findByCourse_Id(int courseId);
    boolean existsByStudent_IdAndCourse_IdAndSemester(int studentId, int courseId, String semester);
}