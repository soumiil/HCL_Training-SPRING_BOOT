package com.jecrc.crudpoject.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(exception = StudentNotFoundException.class)
    public ResponseEntity<String> handleStudentNotFoundException() {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Requested student not found.");
    }
}
