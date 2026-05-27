package com.example.demo.q3.controller;

import com.example.demo.q3.dto.StudentDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")

public class StudentController {
	
	  @PostMapping
	    public ResponseEntity<?> createStudent(@Valid @RequestBody StudentDTO dto,
	                                           BindingResult result) {

	        if (result.hasErrors()) {
	            return ResponseEntity.badRequest()
	                    .body(result.getFieldError().getDefaultMessage());
	        }

	        return ResponseEntity.status(HttpStatus.CREATED)
	                .body("Student created successfully");
	    }
	

}
