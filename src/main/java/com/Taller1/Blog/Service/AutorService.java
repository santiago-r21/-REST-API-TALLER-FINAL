package com.Taller1.Blog.Service;


import com.Taller1.Blog.Model.Autor;
import com.Taller1.Blog.Repository.IautorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService implements IserviceAutor {
   private final IautorRepository autorRepository;

    public AutorService(IautorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }
    @Override
    public List<Autor>listaPost(){
        return autorRepository.findAll();
    }
    @Transactional(readOnly = true)
    @Override
    public Optional<Autor>obtenerPorId(Long id){
        Autor autor=autorRepository.findById(id).orElseThrow();
        return Optional.of(autor);
    }
    @Override
    public Autor guardar(Autor autor){
        return autorRepository.save(autor);
    }
    @Override
    public void  eliminar(Long id){
        autorRepository.deleteById(id);
    }


}
