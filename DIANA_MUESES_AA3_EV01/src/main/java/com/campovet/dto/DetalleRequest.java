package com.campovet.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** Un renglón de la venta: indica productoId O servicioId (solo uno) y la cantidad. */
public record DetalleRequest(
        Long productoId,
        Long servicioId,
        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser al menos 1")
        Integer cantidad) {
}
