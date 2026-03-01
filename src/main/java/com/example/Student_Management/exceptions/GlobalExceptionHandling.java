package com.example.Student_Management.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandling {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<?> getStudentById(StudentNotFoundException e) {
      ErrorResponse response =new ErrorResponse(LocalDateTime.now(),e.getMessage(),"Student Not Found");
      return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
}
