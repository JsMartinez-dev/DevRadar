package com.example.devradar.devradar.usuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(@NotBlank String nombre,
                             @NotBlank @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres") String contrasena) {}
