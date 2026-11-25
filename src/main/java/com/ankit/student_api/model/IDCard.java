package com.ankit.student_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity 
public class IDCard {
    
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idCard_id;
    private String cardNumber;
    public Long getIdCard_id() {
        return idCard_id;
    }
    public void setIdCard_id(Long idCard_id) {
        this.idCard_id = idCard_id;
    }
    @OneToOne 
    @JoinColumn(name="student_id")
    private Student student;

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

}
