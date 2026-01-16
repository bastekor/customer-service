package com.example.customer.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Global exception handler for the application.
 * This class uses Spring's @ControllerAdvice to provide centralized exception handling
 * across all @RequestMapping methods through @ExceptionHandler methods.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

/**
     * Handles CustomerException.
     *
     * @param ex      The CustomerException
     * @param request The current request
     * @return A ResponseEntity with error details
     */
    @ExceptionHandler(CustomerException.class)
    public ResponseEntity<Object> handleCustomerException(CustomerException ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", ex.getMessage());
        body.put("type", "CustomerException");
        body.put("path", request.getDescription(false));

        HttpStatus status = HttpStatus.BAD_REQUEST;
        if (ex.getMessage().toLowerCase().contains("not found")) {
            status = HttpStatus.NOT_FOUND;
        }
        
        return new ResponseEntity<>(body, status);
    }

    /**
     * Handles validation exceptions.
     *
     * @param ex      The MethodArgumentNotValidException
     * @param request The current request
     * @return A ResponseEntity with validation error details
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationExceptions(MethodArgumentNotValidException ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", "Validation error");
        body.put("type", "ValidationException");
        body.put("path", request.getDescription(false));

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        body.put("errors", errors);

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles missing request header exceptions.
     *
     * @param ex      The MissingRequestHeaderException
     * @param request The current request
     * @return A ResponseEntity with error details
     */
    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<Object> handleMissingRequestHeaderException(MissingRequestHeaderException ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());

        // Check if the missing header is x-Bastokor-Adm
        if ("x-Bastekor-Adm".equalsIgnoreCase(ex.getHeaderName())) {
            body.put("message", "Required header 'x-Bastekor-Adm' is missing");
            body.put("type", "MissingBastekorAdmHeaderException");
        } else {
            body.put("message", "Required header is missing: " + ex.getHeaderName());
            body.put("type", "MissingRequestHeaderException");
        }

        body.put("path", request.getDescription(false));

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles all other exceptions.
     *
     * @param ex      The exception
     * @param request The current request
     * @return A ResponseEntity with error details
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleAllExceptions(Exception ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", "An unexpected error occurred");
        body.put("type", ex.getClass().getSimpleName());
        body.put("detail", ex.getMessage());
        body.put("path", request.getDescription(false));

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}