package com.example.EmployeeManagementSpring.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class DatabaseExceptionHandler {

    //If oracle reject the change (unique, foreignkey, check, ...)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleConstraint(DataIntegrityViolationException exception){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                "error", "Data Conflict!",
                "message", "Duplicate email, unknown job/department/manager, or employee still referenced"
        ));
    }

    //example: ?sort=abc
    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<Map<String, String>> handleSort(PropertyReferenceException exception){
        return ResponseEntity.badRequest().body(Map.of(
                "error", "Invalid Input!",
                "message", "Unknown sort field"
        ));
    }

    //Handle code 500 in case the custom query in search throw a different exception
    @ExceptionHandler(org.springframework.dao.InvalidDataAccessApiUsageException.class)
    public ResponseEntity<Map<String, String>> handleBadQuery(Exception e) {
        return ResponseEntity.badRequest().body(Map.of(
                "error", "Invalid Input!", "message", "Invalid query or sort field"));
    }
}
