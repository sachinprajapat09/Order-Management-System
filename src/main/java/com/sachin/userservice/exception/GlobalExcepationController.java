package com.sachin.userservice.exception;

import com.sachin.userservice.dto.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExcepationController {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleExceptionUserNot(UserNotFoundException ex){
        Map<String,String> error= new HashMap<>();
        error.put("messageUser not found", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


     @ExceptionHandler(DuplicatEmailException.class)
    public ResponseEntity<Map<String , String>> handleDupliction(DuplicatEmailException exception){
        Map<String ,String> error = new HashMap<>();
        error.put("messageDuplication", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String , String>> handleExceptionVaildetion(MethodArgumentNotValidException ex){
        Map<String ,String> errorMap = new HashMap<>();
        ex.getFieldErrors().forEach(fieldError ->
                errorMap.putIfAbsent(
                        fieldError.getField(),
                        fieldError.getDefaultMessage()
                )
        );

        return ResponseEntity.badRequest().body(errorMap);
    }

}
