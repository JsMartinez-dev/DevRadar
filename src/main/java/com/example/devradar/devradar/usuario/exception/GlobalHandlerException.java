package com.example.devradar.devradar.usuario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(NombreRepetidoException.class)
    public ResponseEntity<MensajeErrrorResponse> getNombreRepetido(NombreRepetidoException ex){
        MensajeErrrorResponse error = new MensajeErrrorResponse(ex.getMessage(),HttpStatus.CONFLICT.value());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }


}
