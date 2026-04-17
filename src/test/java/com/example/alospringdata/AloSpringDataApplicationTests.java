package com.example.alospringdata;

import com.example.alospringdata.entities.Autor;
import com.example.alospringdata.entities.Capitulo;
import com.example.alospringdata.entities.Editora;
import com.example.alospringdata.entities.Livro;
import com.example.alospringdata.service.AutorService;
import com.example.alospringdata.service.EditoraService;
import com.example.alospringdata.service.LivroService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class AloSpringDataApplicationTests {

    @Autowired
    EditoraService editoraService;

    @Autowired
    LivroService livroService;

    @Autowired
    AutorService autorService;

    @Test
    void contextLoads() {
    }

    @Test
    void getLivro() {
        Livro livro = livroService.getById(22L);
        System.out.println(livro);
    }

    @Test
    void addLivro() {
        Editora editora = editoraService.getId(2l);
        Autor autor = autorService.getId(1L);
        Livro livro = new Livro("Sabor Energetico", editora);
        livro.addAutor(autor);
        livro.addCapitulo(new Capitulo("Introducao", 10));
        livro.addCapitulo(new Capitulo("Referencias Bibliograficas", 112));
        livroService.insert(livro);
    }

    @Test
    public void deleteLivro() {
        livroService.delete(22L);
    }

    @Test
    public void updateLivro() {
        Livro livro = livroService.getById(23L);

        livro.getCapitulos().remove(livro.getCapitulos().size()-1);
        livroService.insert(livro);
    }

}