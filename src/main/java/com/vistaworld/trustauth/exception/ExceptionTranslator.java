package com.vistaworld.trustauth.exception;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ExceptionTranslator extends ResponseEntityExceptionHandler {

    private ExceptionResponse prepareResponse(String message) {
        return ExceptionResponse.builder().message(message).date(ZonedDateTime.now()).build();
    }

    private List<ExceptionResponse> prepareResponses(List<String> messages) {
        List<ExceptionResponse> responses = new ArrayList<>();
        for (String message : messages) {
            responses.add(prepareResponse(message));
        }
        return responses;
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException exception,
                                                                  HttpHeaders headers, HttpStatusCode status,
                                                                  WebRequest request) {

        List<String> messages = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        return new ResponseEntity<>(prepareResponses(messages), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<?> handleDataNotFoundException(DataNotFoundException exception, WebRequest request) {
        return new ResponseEntity<>(prepareResponse(exception.getMessage()), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataConflictException.class)
    public ResponseEntity<?> handleDataConflictException(DataConflictException exception, WebRequest request) {
        return new ResponseEntity<>(prepareResponse(exception.getMessage()), HttpStatus.BAD_REQUEST);
    }
}
