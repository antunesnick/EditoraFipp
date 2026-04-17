package com.example.alospringdata.service;

import com.example.alospringdata.entities.Livro;
import com.example.alospringdata.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    LivroRepository livroRepository;

    public Livro getById(Long id) {
        Livro livro = livroRepository.findById(id).orElse(null);
        return livro;
    }



}
