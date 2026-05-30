package com.pm.patientservice.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(error.getField(), error.getDefaultMessage())
                );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<Map<String,String>> EmailAlreadyExistException(EmailAlreadyExistException ex){
        log.warn("email exist",ex.getMessage());
        Map<String,String> erros = new HashMap<>();

        erros.put("message","email already exist");
        return  ResponseEntity.badRequest().body(erros);
    }



    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String,String>> PatientNotFoundException (PatientNotFoundException  ex){
        log.warn("email exist",ex.getMessage());
        Map<String,String> erros = new HashMap<>();

        erros.put("message","no patient");
        return  ResponseEntity.badRequest().body(erros);
    }
}