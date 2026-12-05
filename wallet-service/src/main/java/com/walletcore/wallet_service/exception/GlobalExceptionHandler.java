package com.walletcore.wallet_service.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<Object> buildResponse(HttpStatus status , String message){
        return buildResponse( status ,message,  null);
    }

    @ExceptionHandler(HandleArgumentException.class)
    public ResponseEntity<Object> handleArgumentException(HandleArgumentException handleArgumentException){
       return buildResponse(HttpStatus.BAD_REQUEST,handleArgumentException.getMessage());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> resourceNotFoundException(ResourceNotFoundException exception){
        return buildResponse(HttpStatus.NOT_FOUND,exception.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<Object> ConflictException(ConflictException exception){
        return buildResponse(HttpStatus.CONFLICT,exception.getMessage());
    }

    private ResponseEntity<Object> buildResponse(HttpStatus status,
                                                 String message,  Map<String, String> errors){
        Map<String,Object> body= new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        if(errors !=null && !errors.isEmpty()){
            body.put("errors",errors);
        }
        return new ResponseEntity<>(body, status);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException exception){
        Map<String, String> errors = new LinkedHashMap<>();

        exception.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(
                        error.getField(),
                        error.getDefaultMessage()));

      return  buildResponse(HttpStatus.BAD_REQUEST,"Validation failed",errors);
    }
}
