package com.cibertec.app.service;

import com.cibertec.app.entity.Cliente;

import java.util.List;

public interface ClienteService {

    public Cliente guardarCliente(Cliente userEntity);
    public List<Cliente> listarTdosoCliente();
    public  Cliente actualizarCliente(Cliente userEntity);
    public void eliminarClienteById(Integer id);
    public Cliente buscarClienteById(Integer id);
}
