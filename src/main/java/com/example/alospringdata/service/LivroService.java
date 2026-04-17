package com.example.alospringdata.service;

import com.example.alospringdata.entities.Capitulo;
import com.example.alospringdata.entities.Livro;
import com.example.alospringdata.repositories.CapituloRepository;
import com.example.alospringdata.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    LivroRepository livroRepository;

    @Autowired
    CapituloRepository capituloRepository;

    public Livro getById(Long id) {
        Livro livro = livroRepository.findById(id).orElse(null);
        return livro;
    }

    public Livro insert(Livro novoLivro) {
        Livro livro;
        try {
            livro = livroRepository.save(novoLivro);
            livro.getCapitulos().forEach(capitulo -> {
                capitulo.setLivro(livro);
                capituloRepository.save(capitulo);
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return livro;
    }

    public boolean delete(Long id) {
        if(getById(id) == null) {
            return false;
        }
        livroRepository.deleteById(id);
        return true;
    }



}
