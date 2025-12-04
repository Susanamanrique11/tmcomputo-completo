package com.sena.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sena.models.entity.OrdenTrabajo;
import com.sena.repository.OrdenTrabajoRepository;

@Service
public class OrdenTrabajoServiceImpl implements OrdenTrabajoService {

    @Autowired
    private OrdenTrabajoRepository ordenTrabajoRepository;

    @Override
    public Optional<OrdenTrabajo> findById(Integer id) {
        return ordenTrabajoRepository.findById(id);
    }

    @Override
    public List<OrdenTrabajo> findAll() {
        return ordenTrabajoRepository.findAll();
    }

    @Override
    public OrdenTrabajo save(OrdenTrabajo ot) {
        return ordenTrabajoRepository.save(ot);
    }

    @Override
    public void deleteById(Integer id) {
        ordenTrabajoRepository.deleteById(id);
    }
}
