package com.campovet.repository;

import com.campovet.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acceso a datos de Rol. JpaRepository ya incluye el CRUD completo. */
public interface RolRepository extends JpaRepository<Rol, Long> {

    boolean existsByNombreIgnoreCase(String nombre);


}
