package com.Taller1.Blog.Service;

import com.Taller1.Blog.Model.Posteo;
import com.Taller1.Blog.Repository.IposteoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PosteoService implements IservicePosteo {

    private final IposteoRepository posteoRepository;

    @Autowired
    public PosteoService (IposteoRepository posteoRepository){
        this.posteoRepository=posteoRepository;
    }

    @Override
    public List<Posteo> TraerTodo() {
        return posteoRepository.findAll() ;
    }

    @Override
    public Optional<Posteo> TraerPorId(Long id) {

        return posteoRepository.findById(id);
    }

    @Override
    public void Guardar(Posteo posteo) {
        posteoRepository.save(posteo);

    }

    @Override
    public void eliminarPosteo(Long id) {
    posteoRepository.deleteById(id);
    }

    @Override
    public void editarPosteo(Long id, Posteo posteoactualizado) {
     Posteo publicado=posteoRepository.findById(id).orElse(null);
     if(publicado != null){
         publicado.setTitulo(posteoactualizado.getTitulo());
         publicado.setAutor(posteoactualizado.getAutor());
         posteoRepository.save(publicado);
     }else{
         throw new RuntimeException("Persona no encontrada");
     }

    }
}
