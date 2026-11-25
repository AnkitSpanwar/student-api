package com.ankit.student_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ankit.student_api.dto.IDCardRequest;
import com.ankit.student_api.model.IDCard;
import com.ankit.student_api.service.IDCardService;

import jakarta.validation.Valid;


@RestController     
@RequestMapping("/idcard")
public class IDCardController {

    private final IDCardService idCardService;
    public IDCardController(IDCardService idCardService) {
        this.idCardService = idCardService;
    }
    @PostMapping
    public ResponseEntity<IDCard> createIDCard(@Valid @RequestBody IDCardRequest idCardRequest) {
        IDCard savedIDCard=idCardService.createIDCard(idCardRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedIDCard);
    }


    
}
