package com.sena.service;

import java.util.List;
import java.util.Optional;

import com.sena.models.entity.Usuario;

public interface UsuarioService {

    Optional<Usuario> findById(Integer id);

    List<Usuario> findAll();

    Usuario save(Usuario u);

    void deleteById(Integer id);
}
