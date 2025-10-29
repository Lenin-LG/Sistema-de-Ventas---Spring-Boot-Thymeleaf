package com.cibertec.app.service.impl;


import com.cibertec.app.entity.Cliente;
import com.cibertec.app.repository.ClienteRepository;
import com.cibertec.app.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    ClienteRepository clienteRepository;

    @Override
    public Cliente guardarCliente(Cliente userEntity) {
        return clienteRepository.save(userEntity);
    }

    @Override
    public List<Cliente> listarTdosoCliente() {
        return  clienteRepository.findAll();
    }

    @Override
    public Cliente actualizarCliente(Cliente userEntity) {
        return clienteRepository.save(userEntity);
    }

    @Override
    public void eliminarClienteById(Integer id) {
            clienteRepository.deleteById(id);
    }

    @Override
    public Cliente buscarClienteById(Integer id) {
        return clienteRepository.getById(id);
    }
}
