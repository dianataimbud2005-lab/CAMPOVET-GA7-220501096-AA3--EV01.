package com.campovet.controller;

import com.campovet.dto.LoginRequest;
import com.campovet.dto.UsuarioRequest;
import com.campovet.entity.Usuario;
import com.campovet.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Endpoints REST de Usuarios (/usuarios) e inicio de sesión (/auth/login). */
@RestController
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/usuarios")
    public List<Usuario> listar() {
        return service.listar();
    }

    @GetMapping("/usuarios/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/usuarios")
    public ResponseEntity<Usuario> crear(@Valid @RequestBody UsuarioRequest cuerpo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(cuerpo));
    }

    @PutMapping("/usuarios/{id}")
    public Usuario actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest cuerpo) {
        return service.actualizar(id, cuerpo);
    }

    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    /** RF17: iniciar sesión con usuario y contraseña. */
    @PostMapping("/auth/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest cuerpo) {
        Usuario usuario = service.iniciarSesion(cuerpo);
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("mensaje", "Inicio de sesión exitoso");
        respuesta.put("usuario", usuario);
        return respuesta;
    }
}
