package com.cibertec.app.service.impl;

import com.cibertec.app.entity.Categoria;
import com.cibertec.app.repository.CategoriaRepository;
import com.cibertec.app.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    CategoriaRepository categoriaRepository;

    @Override
    public List<Categoria> listarTodosCategoria() {
        return categoriaRepository.findAll();
    }
}
