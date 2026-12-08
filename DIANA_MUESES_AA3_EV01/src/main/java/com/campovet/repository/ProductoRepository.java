package com.campovet.repository;

import com.campovet.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acceso a datos de Producto. JpaRepository ya incluye el CRUD completo. */
public interface ProductoRepository extends JpaRepository<Producto, Long> {



}
