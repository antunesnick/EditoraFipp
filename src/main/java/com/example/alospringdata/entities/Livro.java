package com.example.alospringdata.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "liv_id")
    private Long id;

    @Column(name = "liv_titulo")
    private String titulo;

    @ManyToOne()
    @JoinColumn(name = "edi_id",
    foreignKey = @ForeignKey(name = "fk_editora", value = ConstraintMode.CONSTRAINT))
    private Editora ediId;

    @OneToMany(mappedBy = "livro", fetch = FetchType.EAGER)
    private List<Capitulo> capitulos;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "liv_id"),
            inverseJoinColumns = @JoinColumn(name = "aut_id")
    )
    private List<Autor> autores;


    public void setCapitulos(List<Capitulo> capitulos) {
        this.capitulos = capitulos;
    }

    public List<Capitulo> getCapitulos() {
        return capitulos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Editora getEdiId() {
        return ediId;
    }

    public void setEdiId(Editora ediId) {
        this.ediId = ediId;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }
}
