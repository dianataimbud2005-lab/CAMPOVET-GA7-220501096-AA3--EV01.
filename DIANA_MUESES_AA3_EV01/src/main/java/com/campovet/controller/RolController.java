package com.campovet.controller;

import com.campovet.entity.Rol;
import com.campovet.service.RolService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Endpoints REST de Rol: /roles */
@RestController
@RequestMapping("/roles")
public class RolController {

    private final RolService service;

    public RolController(RolService service) {
        this.service = service;
    }

    @GetMapping
    public List<Rol> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Rol buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Rol> crear(@Valid @RequestBody Rol cuerpo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(cuerpo));
    }

    @PutMapping("/{id}")
    public Rol actualizar(@PathVariable Long id, @Valid @RequestBody Rol cuerpo) {
        return service.actualizar(id, cuerpo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
