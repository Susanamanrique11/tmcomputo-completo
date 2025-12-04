package com.sena.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.models.entity.Factura;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Integer> {

}
