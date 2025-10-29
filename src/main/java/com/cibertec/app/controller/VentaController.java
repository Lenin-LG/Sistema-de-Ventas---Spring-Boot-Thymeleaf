package com.cibertec.app.controller;

import com.cibertec.app.entity.DetalleVenta;
import com.cibertec.app.entity.Venta;
import com.cibertec.app.repository.AsesorRepository;
import com.cibertec.app.service.ClienteService;
import com.cibertec.app.service.ProductoService;
import com.cibertec.app.service.VentaService;
import com.cibertec.app.service.impl.VentaServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class VentaController {
    private final VentaService ventaService;
    private final ClienteService clienteService;
    private final ProductoService productoService;
    private final AsesorRepository asesorRepository;

    @GetMapping("/venta")
    public String listarVentas(Model model) {
        model.addAttribute("ventas", ventaService.listarTodas());
        return "venta/index";
    }

    @GetMapping("/venta/new")
    public String nuevaVenta(Model model) {
        Venta venta = new Venta();
        venta.getDetalles().add(new DetalleVenta());
        model.addAttribute("venta", venta);
        model.addAttribute("clientes", clienteService.listarTdosoCliente());
        model.addAttribute("asesores", asesorRepository.findAll());
        model.addAttribute("productos", productoService.listarTdosoProductos());
        return "venta/create";
    }

    @PostMapping("/venta")
    public String guardarVenta(@ModelAttribute("venta") Venta venta) {

        ventaService.guardar(venta);
        return "redirect:/venta";
    }

    @GetMapping("/venta/delete/{id}")
    public String eliminarVenta(@PathVariable Long id) {
        ventaService.eliminar(id);
        return "redirect:/venta";
    }
    @GetMapping("/venta/{id}")
    public String verDetalles(@PathVariable("id") Long id, Model model) {
        Venta venta = ventaService.buscarPorId(id);

        if (venta == null) {
            return "redirect:/venta";
        }

        model.addAttribute("venta", venta);
        model.addAttribute("detalles", venta.getDetalles());
        return "venta/detalle";
    }
}
