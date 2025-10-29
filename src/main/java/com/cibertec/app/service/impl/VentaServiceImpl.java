package com.cibertec.app.service.impl;

import com.cibertec.app.entity.DetalleVenta;
import com.cibertec.app.entity.DetalleVentaId;
import com.cibertec.app.entity.Venta;
import com.cibertec.app.repository.VentaRepository;
import com.cibertec.app.service.VentaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {
    private final VentaRepository ventaRepository;


    @Override
    public List<Venta> listarTodas() {
        return ventaRepository.findAll();
    }

    @Override
    @Transactional
    public Venta guardar(Venta venta) {
        BigDecimal subtotal = BigDecimal.ZERO;

        for (DetalleVenta d : venta.getDetalles()) {
            d.setVenta(venta);

            if (d.getProducto() == null || d.getProducto().getIdProd() == null) {
                throw new IllegalArgumentException("El detalle de venta no tiene producto asociado");
            }

            d.setImporteVta(d.getCantidadVta().multiply(d.getPrecioVta()));
            subtotal = subtotal.add(d.getImporteVta());
        }

        venta.setSubtotal(subtotal);
        venta.setIgv(subtotal.multiply(new BigDecimal("0.18")));
        venta.setTotal(venta.getSubtotal().add(venta.getIgv()));
        venta.setFecha(LocalDateTime.now());

        return ventaRepository.save(venta);
    }

    @Override
    public Venta buscarPorId(Long id) {
        return ventaRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        ventaRepository.deleteById(id);
    }
}
