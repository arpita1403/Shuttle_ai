package com.yusof.ai_backend.exception;

import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public String handle(CustomException ex) {
        return ex.getMessage();
    }
}
