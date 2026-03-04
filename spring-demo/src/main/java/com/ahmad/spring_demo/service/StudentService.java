package com.ahmad.spring_demo.service;

import com.ahmad.spring_demo.dto.StudentDTO;
import com.ahmad.spring_demo.exception.StudentNotFoundException;
import com.ahmad.spring_demo.model.Student;
import com.ahmad.spring_demo.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student addStudent(StudentDTO dto) {
        Student s = new Student();
        s.setName(dto.getName());
        s.setAge(dto.getAge());
        return repo.save(s);
    }

    public Page<Student> getAllStudents(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found"));
    }

    public void deleteStudentById(int id) {
        if (!repo.existsById(id)) {
            throw new StudentNotFoundException("Student not found");
        }
        repo.deleteById(id);
    }

    public Student updateStudent(int id, StudentDTO newData) {
        Student s = repo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found"));
        s.setName(newData.getName());
        s.setAge(newData.getAge());
        return repo.save(s);
    }

    public List<Student> searchByName(String name) {
        return repo.findByName(name);
    }
}