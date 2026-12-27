package com.example.EmployeeManagementSpring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class APIExceptionHandler {
    @ExceptionHandler(InvalidEmployeeException.InvalidInputException.class)
    public ResponseEntity<Map<String, String>> handleInputException(
            InvalidEmployeeException.InvalidInputException exception
    ){
        return ResponseEntity.badRequest().body(Map.of("error", "Invalid Input!", "message", exception.getMessage()));
    }

    @ExceptionHandler(InvalidEmployeeException.DuplicateEmployeeException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateException(
            InvalidEmployeeException.DuplicateEmployeeException exception
    ){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Duplicate Employee!", "message", exception.getMessage()));
    }

    @ExceptionHandler(InvalidEmployeeException.EmployeeNotFound.class)
    public ResponseEntity<Map<String, String>> handleNotFoundException(
            InvalidEmployeeException.EmployeeNotFound exception
    ){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Employee Not Found!", "message", exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(
            MethodArgumentNotValidException exception
    ){
        Map<String, String> message = new HashMap<>();
        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        message.merge(error.getField(),
                                error.getDefaultMessage(),
                                (a, b) -> a + ", " + b));

        //Can be replace by this
//        Map<String, List<String>> fields = new HashMap<>();
//        exception.getBindingResult().getFieldErrors().forEach(error ->
//                fields.computeIfAbsent(error.getField(), key -> new ArrayList<>())
//                        .add(error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(Map.of("error", "Invalid Input!", "message", message));
    }

    @ExceptionHandler(
            {HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class}
    )
    public ResponseEntity<Map<String, String>> handleBadFormatExceptions(
            Exception exception
    ){
        return ResponseEntity.badRequest()
                .body(Map.of("error", "Invalid Input!", "message", "Invalid JSON or value type"));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, String>> handleMethod(HttpRequestMethodNotSupportedException exception) {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(Map.of("error", "Method Not Allowed!", "message", exception.getMessage()));
    }
}
