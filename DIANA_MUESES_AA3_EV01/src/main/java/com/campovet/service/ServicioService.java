package com.campovet.service;

import com.campovet.entity.Servicio;
import com.campovet.exception.RecursoNoEncontradoException;
import com.campovet.repository.ServicioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Lógica de negocio de los servicios veterinarios que se pueden vender (RF01). */
@Service
public class ServicioService {

    private final ServicioRepository repository;

    public ServicioService(ServicioRepository repository) {
        this.repository = repository;
    }

    public List<Servicio> listar() {
        return repository.findAll();
    }

    public Servicio buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Servicio no encontrado con id " + id));
    }

    @Transactional
    public Servicio crear(Servicio servicio) {
        servicio.setId(null);
        return repository.save(servicio);
    }

    @Transactional
    public Servicio actualizar(Long id, Servicio datos) {
        Servicio existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        return repository.save(existente);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.delete(buscarPorId(id));
        repository.flush();
    }
}
