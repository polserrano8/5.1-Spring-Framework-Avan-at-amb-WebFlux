package com.blackjack.app.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

public class GlobalExceptionHandler {
    @ExceptionHandler(GameNotFoundException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGameNotFound(GameNotFoundException ex, ServerHttpRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                request.getURI().getPath(),
                LocalDateTime.now()
        );
        return Mono.just(new ResponseEntity < > (errorResponse, HttpStatus.NOT_FOUND));
    }

    @ExceptionHandler(PlayerNotFoundException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGameNotFound(PlayerNotFoundException ex, ServerHttpRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                request.getURI().getPath(),
                LocalDateTime.now()
        );
        return Mono.just(new ResponseEntity < > (errorResponse, HttpStatus.NOT_FOUND));
    }

    @ExceptionHandler(EmptyFieldException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGameNotFound(EmptyFieldException ex, ServerHttpRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getURI().getPath(),
                LocalDateTime.now()
        );
        return Mono.just(new ResponseEntity < > (errorResponse, HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(UserNameExistsException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGameNotFound(UserNameExistsException ex, ServerHttpRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                request.getURI().getPath(),
                LocalDateTime.now()
        );
        return Mono.just(new ResponseEntity < > (errorResponse, HttpStatus.CONFLICT));
    }

    @ExceptionHandler(GameFinishedException .class)
    public Mono<ResponseEntity<ErrorResponse>> handleGameNotFound(GameFinishedException  ex, ServerHttpRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                request.getURI().getPath(),
                LocalDateTime.now()
        );
        return Mono.just(new ResponseEntity < > (errorResponse, HttpStatus.CONFLICT));
    }

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGeneral(Exception ex, ServerHttpRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getMessage(),
                request.getURI().getPath(),
                LocalDateTime.now()
        );
        return Mono.just(new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR));
    }

}
