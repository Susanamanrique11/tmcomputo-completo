package com.sena.service;

import java.util.List;
import java.util.Optional;

import com.sena.models.entity.OrdenTrabajo;

public interface OrdenTrabajoService {

    Optional<OrdenTrabajo> findById(Integer id);

    List<OrdenTrabajo> findAll();

    OrdenTrabajo save(OrdenTrabajo ot);

    void deleteById(Integer id);
}
