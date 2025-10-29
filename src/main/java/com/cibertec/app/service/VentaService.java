package com.cibertec.app.service;

import com.cibertec.app.entity.Venta;

import java.util.List;

public interface VentaService {
    Venta guardar(Venta venta);
    List<Venta> listarTodas();
    Venta buscarPorId(Long id);
    void eliminar(Long id);
}
