package com.cibertec.app.entity;

import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nroventa")
    private Long nroVenta;

    private LocalDateTime fecha;

    @ManyToOne
    @JoinColumn(name = "idclie")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name="codasesor")
    private Asesor asesor;

    private BigDecimal subtotal;

    private BigDecimal igv;

    private BigDecimal total;

    private BigDecimal ganancia;

    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleVenta> detalles = new ArrayList<>();
}
