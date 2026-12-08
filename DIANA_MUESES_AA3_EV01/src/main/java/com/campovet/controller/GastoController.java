package com.campovet.controller;

import com.campovet.dto.GastoRequest;
import com.campovet.entity.Gasto;
import com.campovet.service.GastoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Endpoints REST de Gastos: /gastos */
@RestController
@RequestMapping("/gastos")
public class GastoController {

    private final GastoService service;

    public GastoController(GastoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Gasto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Gasto buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Gasto> crear(@Valid @RequestBody GastoRequest cuerpo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(cuerpo));
    }

    @PutMapping("/{id}")
    public Gasto actualizar(@PathVariable Long id, @Valid @RequestBody GastoRequest cuerpo) {
        return service.actualizar(id, cuerpo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
