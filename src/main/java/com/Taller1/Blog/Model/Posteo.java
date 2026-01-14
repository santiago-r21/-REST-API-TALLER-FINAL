package com.Taller1.Blog.Model;

import jakarta.persistence.*;

@Entity
@Table(name="Post")
public class Posteo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @OneToMany(mappedBy = "Post")
    private Long Posteo_id;
    private String titulo;
    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;


    public Posteo() {
    }

    public Posteo(Long id, String titulo, Autor autor) {
        this.Posteo_id = id;
        this.titulo = titulo;
        this.autor = autor;
    }

    public Long getId() {
        return Posteo_id;
    }

    public void setId(Long id) {
        this.Posteo_id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}
