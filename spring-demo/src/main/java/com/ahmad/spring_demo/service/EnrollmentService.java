package com.ahmad.spring_demo.service;

import com.ahmad.spring_demo.dto.EnrollRequest;
import com.ahmad.spring_demo.model.Course;
import com.ahmad.spring_demo.model.Enrollment;
import com.ahmad.spring_demo.model.Student;
import com.ahmad.spring_demo.repository.CourseRepository;
import com.ahmad.spring_demo.repository.EnrollmentRepository;
import com.ahmad.spring_demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enroll(EnrollRequest request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (enrollmentRepository.existsByStudent_IdAndCourse_IdAndSemester(
                request.getStudentId(), request.getCourseId(), request.getSemester())) {
            throw new RuntimeException("Already enrolled");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester(request.getSemester());

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getStudentCourses(int studentId){
        return enrollmentRepository.findByStudent_Id(studentId);
    }

    public List<Enrollment> getCourseStudents(int courseId) {
        return enrollmentRepository.findByCourse_Id(courseId);
    }


    public void deleteEnrollment(int id){
        enrollmentRepository.deleteById(id);
    }
}