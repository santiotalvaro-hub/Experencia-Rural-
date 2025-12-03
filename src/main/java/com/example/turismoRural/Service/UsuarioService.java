package com.example.turismoRural.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.turismoRural.Model.Usuario;
import com.example.turismoRural.Repository.UsuarioRepo;

@Service
public class UsuarioService {
    private final UsuarioRepo usuarioRepo;

    public UsuarioService(UsuarioRepo usuarioRepo){
        this.usuarioRepo = usuarioRepo;
    }

    public List<Usuario> getAllUsuarios(){
        return usuarioRepo.findAll();
    }

    public Usuario createUser(Usuario userParaGuardar) {
        return usuarioRepo.save(userParaGuardar);
    }

    public Usuario updateUser(Usuario userParaActualizar) {
        return usuarioRepo.save(userParaActualizar);
    }

    public void deleteUser(Usuario userParaEliminar) {
        usuarioRepo.delete(userParaEliminar);
    }
    
}
