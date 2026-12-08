package com.campovet.service;

import com.campovet.dto.GastoRequest;
import com.campovet.entity.Gasto;
import com.campovet.exception.RecursoNoEncontradoException;
import com.campovet.repository.GastoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/** Lógica de negocio de Gastos (RF05 a RF08). */
@Service
public class GastoService {

    private final GastoRepository repository;
    private final UsuarioService usuarioService;

    public GastoService(GastoRepository repository, UsuarioService usuarioService) {
        this.repository = repository;
        this.usuarioService = usuarioService;
    }

    /** RF06: consultar los gastos registrados. */
    public List<Gasto> listar() {
        return repository.findAll();
    }

    public Gasto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Gasto no encontrado con id " + id));
    }

    /** RF05: registrar un gasto. */
    @Transactional
    public Gasto crear(GastoRequest datos) {
        Gasto gasto = new Gasto();
        copiarDatos(gasto, datos);
        return repository.save(gasto);
    }

    /** RF07: modificar un gasto. */
    @Transactional
    public Gasto actualizar(Long id, GastoRequest datos) {
        Gasto gasto = buscarPorId(id);
        copiarDatos(gasto, datos);
        return repository.save(gasto);
    }

    /** RF08: eliminar un gasto. */
    @Transactional
    public void eliminar(Long id) {
        repository.delete(buscarPorId(id));
    }

    private void copiarDatos(Gasto gasto, GastoRequest datos) {
        gasto.setFecha(datos.fecha() != null ? datos.fecha() : LocalDate.now());
        gasto.setMonto(datos.monto());
        gasto.setDescripcion(datos.descripcion());
        gasto.setUsuario(usuarioService.buscarPorId(datos.usuarioId()));
    }
}
