package com.sena.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.models.entity.Servicio;
import com.sena.service.ServicioService;

@RestController
@RequestMapping("/api/servicios")
@CrossOrigin(origins = "*")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping
    public ResponseEntity<List<Servicio>> listarTodos() {
        return ResponseEntity.ok(servicioService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<Servicio> buscarPorId(@PathVariable Integer id) {
        return servicioService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Servicio> crear(@RequestBody Servicio s) {
        Servicio guardado = servicioService.save(s);
        return ResponseEntity.ok(guardado);
    }

    @PutMapping("/actualizar/{id}")
    public Servicio actualizar(@RequestBody Servicio s, @PathVariable Integer id) {
        Servicio sEnBD = servicioService.findById(id).get();
        sEnBD.setNombre(s.getNombre());
        sEnBD.setPrecio(s.getPrecio());
        return servicioService.save(sEnBD);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        servicioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
