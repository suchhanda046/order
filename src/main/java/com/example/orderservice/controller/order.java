package com.example.orderservice.controller;

import jakarta.persistence.GeneratedValue;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/order")
public class order {
    @GetMapping
    public ResponseEntity<String> order(){
        log.info("order service");
        return new ResponseEntity<>("Order request is successful",HttpStatus.OK);
    }
}
