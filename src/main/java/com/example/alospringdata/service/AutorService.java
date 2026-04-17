package com.example.alospringdata.service;


import com.example.alospringdata.entities.Autor;
import com.example.alospringdata.repositories.AutorRepository;
import org.springframework.stereotype.Service;

@Service
public class AutorService {

    final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public Autor getId(Long id) {
        return autorRepository.findById(id).orElse(null);
    }



}
