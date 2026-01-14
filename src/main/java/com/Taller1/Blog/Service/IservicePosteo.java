package com.Taller1.Blog.Service;

import com.Taller1.Blog.Model.Posteo;

import java.util.List;
import java.util.Optional;

public interface IservicePosteo {
List<Posteo>TraerTodo();
Optional<Posteo> TraerPorId (Long id);
void Guardar(Posteo posteo);
void eliminarPosteo(Long id);
void editarPosteo(Long id, Posteo posteoactualizado);
}
