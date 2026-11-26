package edu.kh.istad.b02m2restapi.exception;


import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice

public interface GlobalException {

    @ExceptionHandler(ResponseStatusException.class)
    public default ResponseEntity<?> handleResponseStatusException(ResponseStatusException e) {
        Map<String, Object> body = new HashMap<>();
        body.put("message", e.getReason());
        body.put("status", e.getStatusCode().value());
        body.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.status(e.getStatusCode())
                .body(body);
    }

}
