package com.campovet.service;

import com.campovet.entity.Rol;
import com.campovet.exception.RecursoNoEncontradoException;
import com.campovet.repository.RolRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Lógica de negocio de Roles (RF17: asignar roles). */
@Service
public class RolService {

    private final RolRepository repository;

    public RolService(RolRepository repository) {
        this.repository = repository;
    }

    public List<Rol> listar() {
        return repository.findAll();
    }

    public Rol buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado con id " + id));
    }

    @Transactional
    public Rol crear(Rol rol) {
        if (repository.existsByNombreIgnoreCase(rol.getNombre())) {
            throw new IllegalArgumentException("Ya existe un rol con ese nombre");
        }
        rol.setId(null);
        return repository.save(rol);
    }

    @Transactional
    public Rol actualizar(Long id, Rol datos) {
        Rol existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        return repository.save(existente);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.delete(buscarPorId(id));
        repository.flush();
    }
}
