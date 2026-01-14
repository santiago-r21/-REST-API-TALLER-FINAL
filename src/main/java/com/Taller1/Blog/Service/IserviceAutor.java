package com.Taller1.Blog.Service;

import com.Taller1.Blog.Model.Autor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface IserviceAutor  {
    List<Autor> listaPost();

    @Transactional(readOnly = true)
    Optional<Autor> obtenerPorId(Long id);

    Autor guardar(Autor autor);

    void  eliminar(Long id);
}
