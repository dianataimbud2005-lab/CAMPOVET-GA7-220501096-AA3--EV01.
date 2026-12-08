package com.campovet.repository;

import com.campovet.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

/** Acceso a datos de Venta. JpaRepository ya incluye el CRUD completo. */
public interface VentaRepository extends JpaRepository<Venta, Long> {



    List<Venta> findByFechaBetween(LocalDate desde, LocalDate hasta);
}
