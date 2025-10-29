package com.cibertec.app.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@NoArgsConstructor
@Getter
@Setter
@Embeddable
public class DetalleVentaId  implements Serializable {
    @Column(name = "nroventa")
    private Long nroVenta;

    @Column(name = "idproducto")
    private Integer idProducto;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleVentaId)) return false;
        DetalleVentaId that = (DetalleVentaId) o;
        return Objects.equals(nroVenta, that.nroVenta) &&
                Objects.equals(idProducto, that.idProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nroVenta, idProducto);
    }
}
