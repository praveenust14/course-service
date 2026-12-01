package com.ust.capstone.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity handleCourseNotFound(CourseNotFoundException ex){
        return new ResponseEntity<>(Map.of("message", ex.getMessage(), "error", "Not Found"),
                HttpStatus.NOT_FOUND);
    }
}
