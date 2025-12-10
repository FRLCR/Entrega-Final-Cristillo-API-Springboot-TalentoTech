package com.franco_cristillo.entrega_final.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Maneja las excepciones ResponseStatusException lanzadas en el modelo o servicio
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleResponseStatusException(ResponseStatusException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("message", ex.getReason());  // Solo el mensaje del error
        errorResponse.put("success", "false");

        return new ResponseEntity<>(errorResponse, ex.getStatusCode());
    }

    // Maneja los errores de validación
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        // Tomar el primer error
        FieldError fieldError = ex.getBindingResult().getFieldError();
        if (fieldError != null) {
            errorResponse.put("message", fieldError.getDefaultMessage());
        } else {
            errorResponse.put("message", "Datos inválidos");
        }
        errorResponse.put("success", "false");
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("message", ex.getLocalizedMessage());  // Mensaje de la excepción personalizada
        errorResponse.put("success", "false");
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
