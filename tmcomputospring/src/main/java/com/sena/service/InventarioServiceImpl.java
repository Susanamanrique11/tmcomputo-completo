package com.sena.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sena.models.entity.Inventario;
import com.sena.repository.InventarioRepository;

@Service
public class InventarioServiceImpl implements InventarioService {

    @Autowired
    private InventarioRepository inventarioRepository;

    @Override
    public Optional<Inventario> findById(Integer id) {
        return inventarioRepository.findById(id);
    }

    @Override
    public List<Inventario> findAll() {
        return inventarioRepository.findAll();
    }

    @Override
    public Inventario save(Inventario p) {
        return inventarioRepository.save(p);
    }

    @Override
    public void deleteById(Integer id) {
        inventarioRepository.deleteById(id);
    }
}
