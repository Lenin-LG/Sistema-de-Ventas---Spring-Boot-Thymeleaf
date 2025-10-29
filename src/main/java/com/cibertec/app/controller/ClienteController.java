package com.cibertec.app.controller;

import com.cibertec.app.entity.Cliente;
import com.cibertec.app.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;




@Controller
public class ClienteController {
    @Autowired
    ClienteService clienteService;

    @GetMapping("/cliente")
    public  String listClientes(Model model){
        model.addAttribute("clientes", clienteService.listarTdosoCliente());
        return "cliente/index";
    }
    @GetMapping("/cliente/new")
    public  String createCliente(Model model){
        Cliente cliente=new Cliente();
        model.addAttribute("cliente",cliente);
        return "cliente/create";
    }
    @PostMapping("/cliente")
    public String saveCliente(@ModelAttribute("cliente")Cliente cliente){
            clienteService.guardarCliente(cliente);
            return "redirect:/cliente";
    }
    @GetMapping("/cliente/edit/{id}")
    public  String editCliente(@PathVariable Integer id,Model model){
        Cliente st=clienteService.buscarClienteById(id);
       model.addAttribute("cliente",st);
        return "cliente/edit";
    }

    @PostMapping("/cliente/{id}")
    public String updateCliente(@PathVariable Integer id,Cliente cliente,Model model) {
        Cliente exitentCliente = clienteService.buscarClienteById(id);
        exitentCliente.setIdClie(id);
        exitentCliente.setRazonSoc(cliente.getRazonSoc());
        exitentCliente.setNombreCiudad(cliente.getDireccionClie());
        exitentCliente.setTelefono(cliente.getTelefono());
        clienteService.actualizarCliente(exitentCliente);
        return "redirect:/cliente";
    }
    @GetMapping("/cliente/delete/{id}")
    public  String deletCliente(@PathVariable Integer id){
        clienteService.eliminarClienteById(id);
        return  "redirect:/cliente";

    }
}
