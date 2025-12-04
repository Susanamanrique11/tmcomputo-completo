package com.sena.service;

import java.util.List;
import java.util.Optional;

import com.sena.models.entity.Factura;

public interface FacturaService {

    Optional<Factura> findById(Integer id);

    List<Factura> findAll();

    Factura save(Factura f);

    void deleteById(Integer id);
}
