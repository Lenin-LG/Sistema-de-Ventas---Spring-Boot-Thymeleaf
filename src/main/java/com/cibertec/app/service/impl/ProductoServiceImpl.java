package com.cibertec.app.service.impl;

import com.cibertec.app.entity.Producto;
import com.cibertec.app.repository.ProductoRepository;
import com.cibertec.app.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductoServiceImpl implements ProductoService {
    @Autowired
    ProductoRepository  productoRepository;

    @Override
    public Producto guardarProducto(Producto productEntity) {
        return productoRepository.save(productEntity);
    }

    @Override
    public List<Producto> listarTdosoProductos() {
        return productoRepository.findAll();
    }

    @Override
    public Producto actualizarProducto(Producto productEntity) {
        return productoRepository.save(productEntity);
    }

    @Override
    public void eliminarProductoById(Integer idProd) {
        productoRepository.deleteById(idProd);
    }

    @Override
    public Producto buscarProductoById(Integer idProd) {
        return productoRepository.getById(idProd);
    }

    @Override
    public Producto buscarProductoByCodigo(String codigo) {
        return productoRepository.buscarProductoByCodigo(codigo);
    }
}
