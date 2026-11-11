package com.example.devradar.devradar.usuario.exception;

public class NombreRepetidoException extends RuntimeException{
    public NombreRepetidoException(String nombre) {
        super("Este nombre: ["+nombre+"], ya se encuentra en uso por otro usuario");
    }
}
