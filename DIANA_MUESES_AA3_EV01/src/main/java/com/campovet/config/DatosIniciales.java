package com.campovet.config;

import com.campovet.entity.Rol;
import com.campovet.repository.RolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Crea los roles iniciales (ADMINISTRADOR y OPERADOR) si la tabla está vacía. */
@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarRoles(RolRepository rolRepository) {
        return args -> {
            if (rolRepository.count() == 0) {
                rolRepository.save(new Rol("ADMINISTRADOR"));
                rolRepository.save(new Rol("OPERADOR"));
            }
        };
    }
}
