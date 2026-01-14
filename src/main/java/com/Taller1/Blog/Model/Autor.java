package com.Taller1.Blog.Model;


import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name="Author")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Autor_id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String email;

    @OneToMany(mappedBy = "autor",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Posteo> posteos;

    public Autor() {
    }

    public Autor(Long id, String name, String email) {
        this.Autor_id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return Autor_id;
    }

    public void setId(Long id) {
        this.Autor_id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
