package com.example.turismoRural.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.turismoRural.Model.Usuario;

public interface UsuarioRepo extends JpaRepository<Usuario, Long> {
    
}
