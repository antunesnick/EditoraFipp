package com.example.alospringdata.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "capitulo")
public class Capitulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cap_id")
    public Long id;

    @Column(name = "cap_titulo")
    public String titulo;

    @Column(name = "cap_pagina")
    public int cap_pagina;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liv_id")
    public Livro livro;

    public Capitulo() {
    }

    public Capitulo(String titulo, int cap_pagina) {
        this.titulo = titulo;
        this.cap_pagina = cap_pagina;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getCap_pagina() {
        return cap_pagina;
    }

    public void setCap_pagina(int cap_pagina) {
        this.cap_pagina = cap_pagina;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    @Override
    public String toString() {
        return "Capitulo{" +
                "cap_pagina=" + cap_pagina +
                ", titulo='" + titulo + '\'' +
                ", id=" + id +
                '}';
    }
}
