package com.campovet.exception;

/** Se lanza cuando se intenta vender más unidades de las disponibles (HTTP 409). */
public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
