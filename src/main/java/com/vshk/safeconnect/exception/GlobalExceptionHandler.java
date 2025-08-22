package com.yourpackage.exception;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleAllExceptions(Exception ex, HttpServletRequest request) {
        return ResponseEntity.status(500)
                .body(Map.of(
                    "message", "Error occurred: " + ex.getMessage(),
                    "path", request.getRequestURI()
                ));
    }
}
