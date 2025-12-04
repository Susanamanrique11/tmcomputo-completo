package com.sena.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sena.models.entity.Usuario;
import com.sena.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping ("/listar")
    public List<Usuario> listarTodos() {
        return usuarioService.findAll();
    }

    @GetMapping("/{id}")
    public Optional <Usuario> buscarPorId(@PathVariable Integer id){
    	return usuarioService.findById(id);
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario u) {
        return usuarioService.save(u);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        usuarioService.deleteById(id);
    }
    
    @PutMapping("/actualizar/{id}")
    public Usuario actualizar(@RequestBody Usuario u, @PathVariable Integer id) {

        Usuario uEnBD = usuarioService.findById(id).get();

        uEnBD.setNombre(u.getNombre());
        uEnBD.setNit(u.getNit());
        uEnBD.setTelefono(u.getTelefono());
        uEnBD.setCorreo(u.getCorreo());
        uEnBD.setContrasena(u.getContrasena());

        return usuarioService.save(uEnBD);
    }

}
