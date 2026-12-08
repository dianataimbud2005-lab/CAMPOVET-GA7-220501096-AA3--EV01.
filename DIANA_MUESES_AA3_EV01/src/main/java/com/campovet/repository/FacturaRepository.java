package com.campovet.repository;

import com.campovet.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acceso a datos de Factura. JpaRepository ya incluye el CRUD completo. */
public interface FacturaRepository extends JpaRepository<Factura, Long> {



}
