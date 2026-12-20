package com.jobportal.jobportal.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String handlerRuntimeException(RuntimeException ex,Model model){

        model.addAttribute("errorMessage",ex.getMessage());

        return "error";
    }
    
}
