package kh.edu.istad.stockMS.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationExceptions(
            MethodArgumentNotValidException e
    ) {
        // none-details errorException
//        return e.getBody();

        // details
        List<Map<String, Object>> errors = new ArrayList<>();
        e.getFieldErrors().forEach((fieldError) -> {
            Map<String, Object> map = new HashMap<>();
            map.put("field", fieldError.getField());
            map.put("reason", fieldError.getDefaultMessage());
            errors.add(map);
        });

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(e.getStatusCode(), "Request content is invalid");

        problemDetail.setProperty("errors", errors);

        return problemDetail;
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e) {
        log.error("Response status exception occurred");
        log.error("Status: {}", e.getStatusCode());
        log.error("Reason: {}", e.getReason());
        Map<String, Object> body = new HashMap<>();
        body.put("message", e.getReason());
        body.put("status", e.getStatusCode());
        body.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.status(e.getStatusCode())
                .body(body);
    }
}
