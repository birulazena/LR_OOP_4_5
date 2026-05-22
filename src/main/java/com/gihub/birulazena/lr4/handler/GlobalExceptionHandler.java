package com.gihub.birulazena.lr4.handler;

import com.gihub.birulazena.lr4.exception.ErrorResponse;
import com.gihub.birulazena.lr4.exception.InvalidTransportIdException;
import com.gihub.birulazena.lr4.exception.TransportNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TransportNotFound.class)
    public ResponseEntity<ErrorResponse> transportNotFoundHandler(TransportNotFound ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("TRANSPORT_NOT_FOUND", ex.getMessage()));
    }

    @ExceptionHandler(InvalidTransportIdException.class)
    public ResponseEntity<ErrorResponse> invalidTransportIdHandler(InvalidTransportIdException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse("TRANSPORT_ID_NULL", ex.getMessage()));
    }

}
