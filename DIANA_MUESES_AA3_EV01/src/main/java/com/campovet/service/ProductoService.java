package com.campovet.service;

import com.campovet.entity.Producto;
import com.campovet.exception.RecursoNoEncontradoException;
import com.campovet.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Lógica de negocio del inventario de productos (RF09, RF10, RF11, RF12). */
@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    /** RF12: consultar el inventario disponible. */
    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id " + id));
    }

    /** RF09: registrar un producto nuevo. */
    @Transactional
    public Producto crear(Producto producto) {
        producto.setId(null);
        return repository.save(producto);
    }

    /** RF10: actualizar la información de un producto. */
    @Transactional
    public Producto actualizar(Long id, Producto datos) {
        Producto existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setCantidadDisponible(datos.getCantidadDisponible());
        existente.setPrecioVenta(datos.getPrecioVenta());
        return repository.save(existente);
    }

    /** RF11: eliminar un producto del inventario. */
    @Transactional
    public void eliminar(Long id) {
        repository.delete(buscarPorId(id));
        repository.flush();
    }
}
