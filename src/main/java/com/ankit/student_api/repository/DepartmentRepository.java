package com.ankit.student_api.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ankit.student_api.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{

    
}
