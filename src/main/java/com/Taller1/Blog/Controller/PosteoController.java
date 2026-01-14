package com.Taller1.Blog.Controller;

import com.Taller1.Blog.Model.Posteo;
import com.Taller1.Blog.Repository.IposteoRepository;
import com.Taller1.Blog.Service.IservicePosteo;
import com.Taller1.Blog.Service.PosteoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Posteo")
public class PosteoController {
    private final PosteoService posteoService;
@Autowired
    public PosteoController(PosteoService posteoService) {
        this.posteoService = posteoService;
    }
    @GetMapping
    public List<Posteo>publicaciones(){
    return posteoService.TraerTodo();
    }
    @GetMapping("/{id}")
    public Optional <Posteo>TraerPorId(@PathVariable Long id){
    return posteoService.TraerPorId(id);
    }
@PostMapping("/nuevo")
    public ResponseEntity<String>nuevoPosteo(@RequestBody Posteo posteo){
     posteoService.Guardar(posteo);
     return ResponseEntity.ok("Se guardo la nueva publicacion");
}
@DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String>eliminarPosteo(@PathVariable Long id){
    posteoService.eliminarPosteo(id);
    return ResponseEntity.ok("Se elimino esa publicacion");
}
@PutMapping("/editar/{id}")
    public ResponseEntity<String>editarPosteo(@PathVariable Long id, @RequestBody Posteo posteoactualizado){
    posteoService.editarPosteo(id,posteoactualizado );
    return ResponseEntity.ok("Se edito la publicacion");
}
}
