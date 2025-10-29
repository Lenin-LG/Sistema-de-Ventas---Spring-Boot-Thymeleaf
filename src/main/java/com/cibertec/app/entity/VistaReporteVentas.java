package com.cibertec.app.entity;

import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "vista_reporte_ventas")
@Getter
@Setter
public class VistaReporteVentas {
    @Id
    private Long nroVenta;
    private LocalDateTime fecha;
    private Integer idCliente;
    private String razonSocial;
    private Integer idAsesorVta;
    private String nombreAsesorVta;
    private BigDecimal subtotal;
    private BigDecimal igv;
    private BigDecimal total;
}
