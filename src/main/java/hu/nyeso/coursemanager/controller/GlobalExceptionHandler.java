package hu.nyeso.coursemanager.controller;

import hu.nyeso.coursemanager.model.EntityNotFoundException;
import hu.nyeso.coursemanager.model.InvalidModelDataException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleEntityNotFoundException(EntityNotFoundException exception) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("error", "Entity not found");
        response.put("message", exception.getMessage());
        response.put("status", HttpStatus.NOT_FOUND.value());
        return response;
    }

    @ExceptionHandler(InvalidModelDataException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleInvalidModelDataException(InvalidModelDataException exception) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("error", "Invalid model data");
        response.put("message", exception.getMessage());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        return response;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidationException(MethodArgumentNotValidException exception) {
        Map<String, Object> response = new LinkedHashMap<>();
        Map<String, String> validationErrors = new LinkedHashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(fieldError ->
                validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage())
        );

        response.put("error", "Validation failed");
        response.put("message", "A kérés érvénytelen adatokat tartalmaz.");
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("validationErrors", validationErrors);

        return response;
    }
}