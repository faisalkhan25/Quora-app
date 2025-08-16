package com.code.quoraapp.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CursorException.class)
    public ResponseEntity<String> invalidCursorException(CursorException e) {
        return new ResponseEntity<>("Date provided is not valid", HttpStatus.BAD_REQUEST);
    }
}
