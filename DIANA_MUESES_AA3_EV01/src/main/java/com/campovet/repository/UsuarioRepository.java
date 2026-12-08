package com.campovet.repository;

import com.campovet.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/** Acceso a datos de Usuario. JpaRepository ya incluye el CRUD completo. */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


    boolean existsByNombreIgnoreCase(String nombre);

    Optional<Usuario> findByNombre(String nombre);

}
