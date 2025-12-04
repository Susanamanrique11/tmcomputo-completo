package com.sena.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.models.entity.Inventario;
import com.sena.service.InventarioService;

@RestController
@RequestMapping("/api/inventario")
@CrossOrigin(origins = "*")
public class InventarioController {

    @Autowired
    private InventarioService inventarioService;

    @GetMapping
    public ResponseEntity<List<Inventario>> listarTodos() {
        return ResponseEntity.ok(inventarioService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<Inventario> buscarPorId(@PathVariable Integer id) {
        return inventarioService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Inventario> crear(@RequestBody Inventario p) {
        Inventario guardado = inventarioService.save(p);
        return ResponseEntity.ok(guardado);
    }

    @PutMapping("/actualizar/{id}")
    public Inventario actualizar(@RequestBody Inventario p, @PathVariable Integer id) {
        Inventario pEnBD = inventarioService.findById(id).get();
        pEnBD.setNombre(p.getNombre());
        pEnBD.setDescripcion(p.getDescripcion());
        pEnBD.setCantidad(p.getCantidad());
        pEnBD.setPrecioUnitario(p.getPrecioUnitario());
        return inventarioService.save(pEnBD);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        inventarioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
