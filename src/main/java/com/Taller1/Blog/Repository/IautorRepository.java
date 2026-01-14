package com.Taller1.Blog.Repository;

import com.Taller1.Blog.Model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IautorRepository extends JpaRepository <Autor,Long> {
}
