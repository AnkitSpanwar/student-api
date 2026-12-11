package com.ankit.student_api.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.ankit.student_api.model.Department;
import com.ankit.student_api.repository.DepartmentRepository;

@Service 
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
      
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }
     @PreAuthorize("hasRole('ADMIN')")
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }
}
