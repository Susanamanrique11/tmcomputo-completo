package com.sena.models.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "ordenes_trabajo")
public class OrdenTrabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ot")
    private Integer id;

    @Column(name = "cliente_ot")
    private String cliente;

    @Column(name = "fecha_ot")
    private LocalDate fecha;

    @Column(name = "descripcion_ot")
    private String descripcion;

    @Column(name = "estado_ot")
    private String estado;

    public OrdenTrabajo() {
    }

    public OrdenTrabajo(Integer id, String cliente, LocalDate fecha,
                        String descripcion, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public OrdenTrabajo(String cliente, LocalDate fecha,
                        String descripcion, String estado) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
