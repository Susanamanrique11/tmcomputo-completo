package com.sena.models.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_factura")
    private Integer id;

    @Column(name = "numero_factura")
    private String numero;

    @Column(name = "fecha_factura")
    private LocalDate fecha;

    @Column(name = "cliente_factura")
    private String cliente;

    @Column(name = "total_factura")
    private Double total;

    @Column(name = "metodo_pago")
    private String metodoPago;

    public Factura() {
    }

    public Factura(Integer id, String numero, LocalDate fecha,
                   String cliente, Double total, String metodoPago) {
        this.id = id;
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
        this.total = total;
        this.metodoPago = metodoPago;
    }

    public Factura(String numero, LocalDate fecha,
                   String cliente, Double total, String metodoPago) {
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
        this.total = total;
        this.metodoPago = metodoPago;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
}
