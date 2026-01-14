//package com.Taller1.Blog.Repository;
//
//import com.Taller1.Blog.Model.Posteo;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Repository
//public class PosteoRepository implements IposteoRepository{
//private final List<Posteo>Posteos=new ArrayList<>();
//
//public PosteoRepository() {
//    Posteos.add(new Posteo(1L,"nueva entrada","pepíto perez"));
//    Posteos.add(new Posteo(2L,"nuevo articulo","Jaime Ortiz"));
//    Posteos.add(new Posteo(3L,"noticias","Sandra Alvarado "));
//    Posteos.add(new Posteo(4L,"nueva sede","Sebastian Orjuela"));
//}
//
//
//    @Override
//    public List<Posteo> findall() {
//        return Posteos;
//    }
//
//    @Override
//    public Posteo findById(Long id) {
//    for(Posteo posteo:Posteos){
//        if(posteo.getId().equals(id)){
//            System.out.println(posteo);
//        }
//    }
//        return null;
//    }
//
//    @Override
//    public void save(Posteo posteo) {
//
//    }
//}
