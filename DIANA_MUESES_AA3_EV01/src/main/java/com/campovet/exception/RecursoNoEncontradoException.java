package com.campovet.exception;

/** Se lanza cuando un registro no existe en la base de datos (HTTP 404). */
public class RecursoNoEncontradoException extends RuntimeException {
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
