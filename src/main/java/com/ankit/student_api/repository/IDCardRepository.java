package com.ankit.student_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ankit.student_api.model.IDCard;

public interface IDCardRepository extends JpaRepository<IDCard, Long> {
    
}
