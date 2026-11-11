package com.example.devradar.devradar.usuario.mapper;

import com.example.devradar.devradar.usuario.dto.*;
import com.example.devradar.devradar.usuario.models.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {
    public UsuarioCommand toCommand(UsuarioRequest request) {
        return new UsuarioCommand(request.nombre(), request.contrasena());
    }

    public UsuarioResult toResult(Usuario usuario) {
        return new UsuarioResult(usuario.getId(), usuario.getNombre());
    }

    public UsuarioResponse toResponse(UsuarioResult result) {
        return new UsuarioResponse(result.id(), result.nombre());
    }
}
