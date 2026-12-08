package com.campovet.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Datos para registrar o modificar un gasto (RF05, RF07). */
public record GastoRequest(
        LocalDate fecha,

        @NotNull(message = "El monto es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor que 0")
        BigDecimal monto,

        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 255, message = "La descripción no puede superar 255 caracteres")
        String descripcion,

        @NotNull(message = "El usuario es obligatorio")
        Long usuarioId) {
}
