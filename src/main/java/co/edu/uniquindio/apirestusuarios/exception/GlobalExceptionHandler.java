package co.edu.uniquindio.apirestusuarios.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400 - Validaciones DTO (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> validationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

        Map<String, Object> body = new HashMap<>();
        body.put("message", "Validation failed");
        body.put("errors", errors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 404 y 409 (tus excepciones)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> runtimeErrors(RuntimeException ex) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        if (ex instanceof UserNotFoundException) status = HttpStatus.NOT_FOUND;
        if (ex instanceof EmailAlreadyExistsException) status = HttpStatus.CONFLICT;

        return ResponseEntity.status(status).body(Map.of(
                "message", ex.getMessage()
        ));
    }
}
