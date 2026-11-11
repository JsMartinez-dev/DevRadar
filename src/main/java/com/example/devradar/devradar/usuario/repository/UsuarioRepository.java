package com.example.devradar.devradar.usuario.repository;

import com.example.devradar.devradar.usuario.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


    boolean existsByNombre(String nombre);

}
