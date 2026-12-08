package com.campovet.service;

import com.campovet.dto.DetalleRequest;
import com.campovet.dto.VentaRequest;
import com.campovet.entity.DetalleVenta;
import com.campovet.entity.Producto;
import com.campovet.entity.Servicio;
import com.campovet.entity.Venta;
import com.campovet.exception.RecursoNoEncontradoException;
import com.campovet.repository.VentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Lógica de negocio de Ventas (RF01 a RF04 y RF13).
 * Si algo falla (por ejemplo, falta de existencias) la transacción se revierte completa.
 */
@Service
public class VentaService {

    private final VentaRepository repository;
    private final UsuarioService usuarioService;
    private final ProductoService productoService;
    private final ServicioService servicioService;

    public VentaService(VentaRepository repository, UsuarioService usuarioService,
                        ProductoService productoService, ServicioService servicioService) {
        this.repository = repository;
        this.usuarioService = usuarioService;
        this.productoService = productoService;
        this.servicioService = servicioService;
    }

    /** RF02: consultar ventas (opcionalmente por rango de fechas). */
    public List<Venta> listar(LocalDate desde, LocalDate hasta) {
        if (desde != null && hasta != null) {
            return repository.findByFechaBetween(desde, hasta);
        }
        return repository.findAll();
    }

    public Venta buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Venta no encontrada con id " + id));
    }

    /** RF01 + RF13: registra la venta y descuenta el inventario automáticamente. */
    @Transactional
    public Venta crear(VentaRequest request) {
        Venta venta = new Venta();
        construirVenta(venta, request);
        return repository.save(venta);
    }

    /** RF03: modifica una venta. Primero devuelve el inventario anterior y luego aplica los nuevos detalles. */
    @Transactional
    public Venta actualizar(Long id, VentaRequest request) {
        Venta venta = buscarPorId(id);
        devolverInventario(venta);
        venta.getDetalles().clear();
        construirVenta(venta, request);
        return repository.save(venta);
    }

    /** RF04: elimina la venta y devuelve las existencias al inventario. */
    @Transactional
    public void eliminar(Long id) {
        Venta venta = buscarPorId(id);
        devolverInventario(venta);
        repository.delete(venta);
        repository.flush();
    }

    // ---------- métodos privados de apoyo ----------

    private void construirVenta(Venta venta, VentaRequest request) {
        venta.setUsuario(usuarioService.buscarPorId(request.usuarioId()));
        venta.setFecha(request.fecha() != null ? request.fecha() : LocalDate.now());

        for (DetalleRequest d : request.detalles()) {
            boolean esProducto = d.productoId() != null;
            boolean esServicio = d.servicioId() != null;
            if (esProducto == esServicio) {
                throw new IllegalArgumentException("Cada detalle debe indicar productoId o servicioId (solo uno)");
            }

            DetalleVenta detalle = new DetalleVenta();
            detalle.setCantidad(d.cantidad());

            if (esProducto) {
                Producto producto = productoService.buscarPorId(d.productoId());
                producto.descontarExistencias(d.cantidad()); // RF13
                detalle.setProducto(producto);
                detalle.setPrecioUnitario(producto.getPrecioVenta());
            } else {
                Servicio servicio = servicioService.buscarPorId(d.servicioId());
                detalle.setServicio(servicio);
                detalle.setPrecioUnitario(servicio.getPrecio());
            }

            detalle.calcularSubtotal();
            venta.agregarDetalle(detalle);
        }
        venta.calcularTotal();
    }

    private void devolverInventario(Venta venta) {
        for (DetalleVenta detalle : venta.getDetalles()) {
            if (detalle.getProducto() != null) {
                detalle.getProducto().reponerExistencias(detalle.getCantidad());
            }
        }
    }
}
