package com.sena.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.models.entity.Factura;
import com.sena.service.FacturaService;

@RestController
@RequestMapping("/api/facturas")
@CrossOrigin(origins = "*")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @GetMapping
    public ResponseEntity<List<Factura>> listarTodos() {
        return ResponseEntity.ok(facturaService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<Factura> buscarPorId(@PathVariable Integer id) {
        return facturaService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Factura> crear(@RequestBody Factura f) {
        Factura guardada = facturaService.save(f);
        return ResponseEntity.ok(guardada);
    }

    @PutMapping("/actualizar/{id}")
    public Factura actualizar(@RequestBody Factura f, @PathVariable Integer id) {
        Factura fEnBD = facturaService.findById(id).get();
        fEnBD.setNumero(f.getNumero());
        fEnBD.setFecha(f.getFecha());
        fEnBD.setCliente(f.getCliente());
        fEnBD.setTotal(f.getTotal());
        fEnBD.setMetodoPago(f.getMetodoPago());
        return facturaService.save(fEnBD);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        facturaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
