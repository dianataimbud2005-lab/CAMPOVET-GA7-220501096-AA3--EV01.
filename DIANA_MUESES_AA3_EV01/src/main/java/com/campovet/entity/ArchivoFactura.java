package com.campovet.entity;

import jakarta.persistence.*;

/** Tabla ARCHIVO_FACTURA: archivos digitales adjuntos a una factura (Factura 1 --- * Archivo). */
@Entity
@Table(name = "archivo_factura")
public class ArchivoFactura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_archivo")
    private Long id;

    @Column(name = "nombre_archivo", nullable = false, length = 150)
    private String nombreArchivo;

    @Column(nullable = false, length = 255)
    private String ruta;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_factura", nullable = false)
    private Factura factura;

    public ArchivoFactura() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreArchivo() { return nombreArchivo; }
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }
    public String getRuta() { return ruta; }
    public void setRuta(String ruta) { this.ruta = ruta; }
    public Factura getFactura() { return factura; }
    public void setFactura(Factura factura) { this.factura = factura; }
}
