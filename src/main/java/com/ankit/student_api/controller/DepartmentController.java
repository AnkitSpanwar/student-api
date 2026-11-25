package com.ankit.student_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ankit.student_api.model.Department;
import com.ankit.student_api.service.DepartmentService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("departments")
public class DepartmentController {
    private final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }
    @PostMapping
    public ResponseEntity<Department> createDepartment(@Valid @RequestBody Department department){

        Department savedDepartment=departmentService.createDepartment(department);
         return ResponseEntity.status(201).body(savedDepartment);
    }
    

    
}
