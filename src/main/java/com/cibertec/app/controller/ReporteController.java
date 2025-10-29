package com.cibertec.app.controller;

import com.cibertec.app.repository.VistaReporteVentasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class ReporteController {
    @Autowired
    private VistaReporteVentasRepository vistaRepo;

    @GetMapping("/reporte/ventas")
    public String reporteVentas(Model model) {
        model.addAttribute("reportes", vistaRepo.findAll());
        return "reporte/ventas";
    }
}
