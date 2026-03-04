package com.ahmad.spring_demo.repository;


import com.ahmad.spring_demo.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}