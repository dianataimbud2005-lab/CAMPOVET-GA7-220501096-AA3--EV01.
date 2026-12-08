package com.campovet.repository;

import com.campovet.entity.ArchivoFactura;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acceso a datos de ArchivoFactura. JpaRepository ya incluye el CRUD completo. */
public interface ArchivoFacturaRepository extends JpaRepository<ArchivoFactura, Long> {



}
