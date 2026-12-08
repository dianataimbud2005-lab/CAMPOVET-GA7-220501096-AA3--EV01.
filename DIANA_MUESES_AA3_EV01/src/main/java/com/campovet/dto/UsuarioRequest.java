package com.campovet.dto;

import jakarta.validation.constraints.*;

/** Datos para registrar o actualizar un usuario (RF17). */
public record UsuarioRequest(
        @NotBlank(message = "El nombre de usuario es obligatorio")
        @Size(max = 80, message = "El nombre no puede superar 80 caracteres")
        String nombre,
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, message = "La contraseña debe tener mínimo 6 caracteres")
        String contrasena,
        @NotNull(message = "El rol es obligatorio")
        Long rolId) {}
