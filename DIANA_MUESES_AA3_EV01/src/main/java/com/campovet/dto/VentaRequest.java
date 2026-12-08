package com.campovet.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

/** Datos para registrar o modificar una venta (RF01, RF03). */
public record VentaRequest(
        @NotNull(message = "El usuario es obligatorio")
        Long usuarioId,

        LocalDate fecha,

        @NotEmpty(message = "La venta debe tener al menos un detalle")
        List<@Valid DetalleRequest> detalles) {
}
