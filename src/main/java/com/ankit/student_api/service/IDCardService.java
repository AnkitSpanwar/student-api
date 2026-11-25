package com.ankit.student_api.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ankit.student_api.dto.IDCardRequest;
import com.ankit.student_api.model.IDCard;
import com.ankit.student_api.model.Student;
import com.ankit.student_api.repository.IDCardRepository;
import com.ankit.student_api.repository.StudentRepository;

@Service 
public class IDCardService {

    private final IDCardRepository idCardRepository;
    private final StudentRepository studentRepository;

    public IDCardService(IDCardRepository idCardRepository, StudentRepository studentRepository) {
        this.idCardRepository = idCardRepository;
        this.studentRepository = studentRepository;
    }
    
    public IDCard createIDCard(IDCardRequest idCardRequest){

        Student student=studentRepository.findById(idCardRequest.getStudentId())
        .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        IDCard idCard=new IDCard();
        idCard.setStudent(student);
        idCard.setCardNumber(idCardRequest.getCardNumber());
        return idCardRepository.save(idCard);

    }
}
