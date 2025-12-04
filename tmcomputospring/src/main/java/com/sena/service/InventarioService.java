package com.sena.service;

import java.util.List;
import java.util.Optional;

import com.sena.models.entity.Inventario;

public interface InventarioService {

    Optional<Inventario> findById(Integer id);

    List<Inventario> findAll();

    Inventario save(Inventario p);

    void deleteById(Integer id);
}
