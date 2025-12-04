package com.sena.service;

import java.util.List;
import java.util.Optional;

import com.sena.models.entity.Servicio;

public interface ServicioService {

    Optional<Servicio> findById(Integer id);

    List<Servicio> findAll();

    Servicio save(Servicio s);

    void deleteById(Integer id);
}
