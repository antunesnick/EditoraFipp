package com.example.alospringdata;

import com.example.alospringdata.entities.Autor;
import com.example.alospringdata.entities.Capitulo;
import com.example.alospringdata.entities.Livro;
import com.example.alospringdata.service.LivroService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class AloSpringDataApplicationTests {

    @Autowired
    LivroService livroService;

    @Test
    void contextLoads() {
    }

    @Test
    void getLivro() {
        Livro livro = livroService.getById(2L);

        System.out.println(livro.getTitulo());
        System.out.println(livro.getEdiId().getNome());

        List<Capitulo> capitulos = livro.getCapitulos();

        capitulos.forEach(capitulo -> {
            System.out.println(capitulo.getTitulo());
        });

        List<Autor> autores = livro.getAutores();

        autores.forEach(autor -> {
            System.out.println(autor.getNome());
            System.out.println(autor.getNacionalidade());
            System.out.println("-------------------------------------");
        });
    }

}
