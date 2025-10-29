package com.cibertec.app.service;

import com.cibertec.app.entity.Producto;

import java.util.List;

public interface ProductoService {
    
    public Producto guardarProducto(Producto productEntity);
    public List<Producto> listarTdosoProductos();
    public  Producto actualizarProducto(Producto productEntity);
    public void eliminarProductoById(Integer idProd);
    public  Producto buscarProductoById(Integer idProd);
    public  Producto buscarProductoByCodigo(String codigo);
}
