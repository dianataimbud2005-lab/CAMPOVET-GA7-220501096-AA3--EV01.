package com.campovet.dto;

import jakarta.validation.constraints.NotBlank;

/** Credenciales para iniciar sesión (RF17). */
public record LoginRequest(
        @NotBlank(message = "El usuario es obligatorio") String nombre,
        @NotBlank(message = "La contraseña es obligatoria") String contrasena) {
}
