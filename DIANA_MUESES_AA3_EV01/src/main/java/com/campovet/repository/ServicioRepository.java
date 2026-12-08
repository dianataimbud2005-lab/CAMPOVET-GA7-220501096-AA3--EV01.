package com.campovet.repository;

import com.campovet.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acceso a datos de Servicio. JpaRepository ya incluye el CRUD completo. */
public interface ServicioRepository extends JpaRepository<Servicio, Long> {



}
