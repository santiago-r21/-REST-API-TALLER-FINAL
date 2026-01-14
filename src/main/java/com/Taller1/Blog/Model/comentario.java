package com.Taller1.Blog.Model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="comments")
public class comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Comentario_id;
    @Column(nullable = false)
    private String text;
    @Column(nullable = false)
    private LocalDateTime CreatedAt;
    @ManyToOne
    @JoinColumn(name = "Posteo_id")
    private Posteo posteo;

    public comentario() {
    }

    public comentario(Long id, String text, LocalDateTime createdAt) {
        this.Comentario_id = id;
        this.text = text;
        CreatedAt = createdAt;
    }

    public Long getId() {
        return Comentario_id;
    }

    public void setId(Long id) {
        this.Comentario_id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedAt() {
        return CreatedAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        CreatedAt = createdAt;
    }
}
