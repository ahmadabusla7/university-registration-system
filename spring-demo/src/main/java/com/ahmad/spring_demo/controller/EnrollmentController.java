package com.ahmad.spring_demo.controller;
import com.ahmad.spring_demo.dto.EnrollRequest;
import com.ahmad.spring_demo.model.Enrollment;
import com.ahmad.spring_demo.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {


        private final EnrollmentService enrollmentService;

        public EnrollmentController(EnrollmentService enrollmentService) {
            this.enrollmentService = enrollmentService;
        }

        @PostMapping
        public Enrollment enroll(@Valid @RequestBody EnrollRequest request) {
            return enrollmentService.enroll(request);
        }

    @GetMapping("/student/{id}")
    public List<Enrollment> getStudentCourses(@PathVariable int id){
        return enrollmentService.getStudentCourses(id);
    }

    @GetMapping("/course/{id}")
    public List<Enrollment> getCourseStudents(@PathVariable int id){
        return enrollmentService.getCourseStudents(id);
    }


    @DeleteMapping("/{id}")
    public void deleteEnrollment(@PathVariable int id){
        enrollmentService.deleteEnrollment(id);
    }
    }
