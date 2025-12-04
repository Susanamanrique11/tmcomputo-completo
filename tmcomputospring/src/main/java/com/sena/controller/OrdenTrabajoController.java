package com.sena.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.models.entity.OrdenTrabajo;
import com.sena.service.OrdenTrabajoService;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "*")
public class OrdenTrabajoController {

    @Autowired
    private OrdenTrabajoService ordenTrabajoService;

    @GetMapping
    public ResponseEntity<List<OrdenTrabajo>> listarTodos() {
        return ResponseEntity.ok(ordenTrabajoService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<OrdenTrabajo> buscarPorId(@PathVariable Integer id) {
        return ordenTrabajoService.findById(id);
    }

    @PostMapping
    public ResponseEntity<OrdenTrabajo> crear(@RequestBody OrdenTrabajo ot) {
        OrdenTrabajo guardada = ordenTrabajoService.save(ot);
        return ResponseEntity.ok(guardada);
    }

    @PutMapping("/actualizar/{id}")
    public OrdenTrabajo actualizar(@RequestBody OrdenTrabajo ot, @PathVariable Integer id) {
        OrdenTrabajo otEnBD = ordenTrabajoService.findById(id).get();
        otEnBD.setCliente(ot.getCliente());
        otEnBD.setFecha(ot.getFecha());
        otEnBD.setDescripcion(ot.getDescripcion());
        otEnBD.setEstado(ot.getEstado());
        return ordenTrabajoService.save(otEnBD);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        ordenTrabajoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
