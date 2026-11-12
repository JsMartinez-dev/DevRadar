package com.example.devradar.devradar.usuario.controller;

import com.example.devradar.devradar.usuario.dto.UsuarioRequest;
import com.example.devradar.devradar.usuario.dto.UsuarioResponse;
import com.example.devradar.devradar.usuario.mapper.UsuarioMapper;
import com.example.devradar.devradar.usuario.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService service;
    private final UsuarioMapper mapper;

    public UsuarioController(UsuarioService service, UsuarioMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> registrar(@Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(service.registrar(mapper.toCommand(request))));
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listar().stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/hola")
    public String hola(){
        return "hola";
    }
    @GetMapping("/adios")
    public String adios(){
        return "adios";
    }
}
