package com.ahmad.spring_demo.controller;
import com.ahmad.spring_demo.dto.StudentDTO;
import com.ahmad.spring_demo.model.Student;
import com.ahmad.spring_demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @GetMapping
    public Page<Student> getAllStudents(Pageable pageable) {
        return studentService.getAllStudents(pageable);
    }

@PostMapping
    public void addStudent( @Valid @RequestBody StudentDTO dto){
       studentService.addStudent(dto);
    }


    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
      return   studentService.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable int id){
        studentService.deleteStudentById(id);
    }

@PutMapping("/{id}")
    public void updateStudent( @PathVariable  int id,@Valid @RequestBody StudentDTO newData){
studentService.updateStudent(id, newData);

    }

    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String name) {
        return studentService.searchByName(name);
    }
}
