package com.campovet.repository;

import com.campovet.entity.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acceso a datos de Gasto. JpaRepository ya incluye el CRUD completo. */
public interface GastoRepository extends JpaRepository<Gasto, Long> {



}
