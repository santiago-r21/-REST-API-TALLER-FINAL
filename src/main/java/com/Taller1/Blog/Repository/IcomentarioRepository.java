package com.Taller1.Blog.Repository;

import com.Taller1.Blog.Model.comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IcomentarioRepository extends JpaRepository<comentario,Long> {
}
