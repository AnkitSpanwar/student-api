package com.ankit.student_api.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.ankit.student_api.dto.StudentRequest;
import com.ankit.student_api.dto.StudentResponse;
import com.ankit.student_api.model.Student;
import com.ankit.student_api.service.StudentService;

import jakarta.validation.Valid;



@RestController
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/hello")
    public String hello() {
        return "hello from my student API!";
    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentResponse>>getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping("/students")
    public ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody StudentRequest studentRequest) { 
        StudentResponse student=studentService.createStudent(studentRequest);
        URI location=ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(student.getId())
        .toUri();
        return ResponseEntity.created(location).body(student);
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
         @PathVariable Long id,
         @RequestBody Student student) {
        
        return ResponseEntity.ok(studentService.updateStudent(id,student));
    }
    
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
    
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
}
