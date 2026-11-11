package com.example.devradar.devradar.usuario.service;

import com.example.devradar.devradar.usuario.dto.UsuarioCommand;
import com.example.devradar.devradar.usuario.dto.UsuarioResult;
import com.example.devradar.devradar.usuario.exception.NombreRepetidoException;
import com.example.devradar.devradar.usuario.mapper.UsuarioMapper;
import com.example.devradar.devradar.usuario.models.Usuario;
import com.example.devradar.devradar.usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository repository, UsuarioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public UsuarioResult registrar(UsuarioCommand command) {

        if(repository.existsByNombre(command.nombre())){
            throw new NombreRepetidoException(command.nombre());
        }

        Usuario saved = repository.save(new Usuario(command.nombre(), passwordEncoder.encode(command.contrasena())));
        return mapper.toResult(saved);
    }

    public List<UsuarioResult> listar() {
        return repository.findAll().stream().map(mapper::toResult).toList();
    }
}
