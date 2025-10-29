package com.cibertec.app.entity;

import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Getter
@Setter
@Table(name = "detalle_ventas")
public class DetalleVenta {
    @EmbeddedId
    private DetalleVentaId id= new DetalleVentaId();;
    @ManyToOne
    @MapsId("nroVenta")
    @JoinColumn(name = "nroventa")
    private Venta venta;

    @ManyToOne
    @MapsId("idProducto")
    @JoinColumn(name = "idproducto")
    private Producto producto;
    @Column(name = "cantidad_vta", precision = 8, scale = 2)
    private BigDecimal cantidadVta;

    @Column(name = "precio_vta", precision = 8, scale = 2)
    private BigDecimal precioVta;

    @Column(name = "importe_vta", precision = 8, scale = 2)
    private BigDecimal importeVta;

    @Column(name = "precio_compra", precision = 8, scale = 2)
    private BigDecimal precioCompra;
}
