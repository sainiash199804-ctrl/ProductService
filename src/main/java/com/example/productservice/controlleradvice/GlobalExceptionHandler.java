package com.example.productservice.controlleradvice;

import com.example.productservice.dtos.ExceptionDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<String> handleArithmeticException(ArithmeticException ex) {
        return ResponseEntity.status(500).body("Arithmetic Exception occurred: " + ex.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDto> handleProductnotFound(Exception ex) {
        ExceptionDto exceptionDto = new ExceptionDto();
        exceptionDto.setMessage(ex.getMessage());
        return ResponseEntity.status(500).body(exceptionDto);
    }
}
