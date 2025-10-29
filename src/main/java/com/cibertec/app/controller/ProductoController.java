package com.cibertec.app.controller;

import com.cibertec.app.entity.Producto;
import com.cibertec.app.service.CategoriaService;
import com.cibertec.app.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class ProductoController {

    @Autowired
    private  ProductoService productoService;

    @Autowired
    private CategoriaService categoriaService;



    @GetMapping("/producto")
    public  String listProductos(Model model){

        model.addAttribute("productos",productoService.listarTdosoProductos());
        model.addAttribute("categoriaList",categoriaService.listarTodosCategoria());
        return  "producto/index";

    }
    @GetMapping("/producto/new")
    public  String createProducto(Model model){
        Producto producto=new Producto();
        model.addAttribute("producto",producto);
        model.addAttribute("categoriaList",categoriaService.listarTodosCategoria());
        return "producto/create";
    }
    @PostMapping("/producto")
    public  String saveProducto(@ModelAttribute("producto") Producto producto) {
        productoService.guardarProducto(producto);
        return "redirect:/producto";
    }
    @GetMapping("/producto/edit/{id}")
    public  String editProducto(@PathVariable Integer id, Model model){
        Producto st=productoService.buscarProductoById(id);
        model.addAttribute("producto",st);
        model.addAttribute("categoriaList",categoriaService.listarTodosCategoria());
        return  "producto/edit";
    }

    @PostMapping("/producto/{id}")
    public String updateProducto(@PathVariable Integer id,
                                 Producto producto, Model model){
        Producto exitentProducto=productoService.buscarProductoById(id);
        exitentProducto.setIdProd(id);
        exitentProducto.setDescripcion(producto.getDescripcion());
        exitentProducto.setPrecioCompra(producto.getPrecioCompra());
        exitentProducto.setPrecioVenta(producto.getPrecioVenta());
        exitentProducto.setStock(producto.getStock());
        exitentProducto.setCategoria(producto.getCategoria());
        productoService.actualizarProducto(exitentProducto);
        return "redirect:/producto";
    }
    @GetMapping("/producto/{id}")
    public  String deleteProducto(@PathVariable Integer id){
        productoService.eliminarProductoById(id);
        return "redirect:/producto";
    }

    @GetMapping("/productos/{id}/precio")
    @ResponseBody
    public Map<String, Object> obtenerPrecio(@PathVariable Integer id) {
        Producto producto = productoService.buscarProductoById(id);
        return Map.of("precioVenta", producto.getPrecioVenta());
    }



}
