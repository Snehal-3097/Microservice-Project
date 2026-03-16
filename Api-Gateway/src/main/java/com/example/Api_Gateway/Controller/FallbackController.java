package com.example.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/user")
    public Mono<ResponseEntity<Map<String, Object>>> userFallback() {
        return Mono.just(
                ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(buildResponse(
                                "User Service is currently unavailable",
                                "USER-SERVICE"
                        ))
        );
    }

    @GetMapping("/hotel")
    public Mono<ResponseEntity<Map<String, Object>>> hotelFallback() {
        return Mono.just(
                ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(buildResponse(
                                "Hotel Service is currently unavailable",
                                "HOTEL-SERVICE"
                        ))
        );
    }

    @GetMapping("/rating")
    public Mono<ResponseEntity<Map<String, Object>>> ratingFallback() {
        return Mono.just(
                ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(buildResponse(
                                "Rating Service is currently unavailable",
                                "RATING-SERVICE"
                        ))
        );
    }

    @GetMapping("/default")
    public Mono<ResponseEntity<Map<String, Object>>> defaultFallback() {
        return Mono.just(
                ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(buildResponse(
                                "Service is currently unavailable",
                                "UNKNOWN-SERVICE"
                        ))
        );
    }

    /**
     * Build standard fallback response
     */
    private Map<String, Object> buildResponse(String message, String service) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", message);
        response.put("service", service);
        response.put("status", HttpStatus.SERVICE_UNAVAILABLE.value());
        response.put("error", "Service Unavailable");
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("suggestion", "Please try again after some time");
        return response;
    }
}