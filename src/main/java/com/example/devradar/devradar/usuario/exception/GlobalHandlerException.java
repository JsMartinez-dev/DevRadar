package com.example.devradar.devradar.usuario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(NombreRepetidoException.class)
    public ResponseEntity<MensajeErrrorResponse> getNombreRepetido(NombreRepetidoException ex){
        MensajeErrrorResponse error = new MensajeErrrorResponse(ex.getMessage(),HttpStatus.CONFLICT.value());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MensajeErrrorResponse> getNombreRepetido(MethodArgumentNotValidException ex){
        MensajeErrrorResponse error = new MensajeErrrorResponse(ex.getBindingResult().toString(),ex.getErrorCount());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }


}
