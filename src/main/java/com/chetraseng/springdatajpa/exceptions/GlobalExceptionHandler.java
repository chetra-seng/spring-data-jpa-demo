package com.chetraseng.springdatajpa.exceptions;

import com.chetraseng.springdatajpa.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(exception = {ResourceNotFoundException.class})
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public ErrorResponseDto handleResourceNotFound(ResourceNotFoundException ex) {
//        return ErrorResponseDto.builder()
////                .code(HttpStatus.NOT_FOUND.value())
//                .code(404)
//                .message(ex.getLocalizedMessage())
//                .build();
//    }

@ExceptionHandler(exception = {ResourceNotFoundException.class})
public ResponseEntity<ErrorResponseDto> handleResourceNotFound(ResourceNotFoundException ex) {
        ErrorResponseDto dto = ErrorResponseDto.builder()
//                .code(HttpStatus.NOT_FOUND.value())
                .code(69)
                .message(ex.getLocalizedMessage())
                .build();

        return ResponseEntity.status(404).body(dto);
}}

