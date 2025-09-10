package com.example.demo.Repository;
import com.example.demo.Model.Posteo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PosteoRepository implements IposteoRespository {
    private List<Posteo> posteos = new ArrayList<>();
    public PosteoRepository(){
        posteos.add(new Posteo(2L, "Cosecha de esperanza", "María"));
        posteos.add(new Posteo(1L, "El aroma del café", "Pepito"));
        posteos.add(new Posteo(3L, "Tradición cafetera", "Juan"));
        posteos.add(new Posteo(4L, "Sabores de Colombia", "Ana"));
        posteos.add(new Posteo(5L, "Pasión por el grano", "Luis"));
        posteos.add(new Posteo(6L, "Desde las montañas", "Sofía"));
        posteos.add(new Posteo(7L, "Cultivo con amor", "Carlos"));
        posteos.add(new Posteo(8L, "Raíces del café", "Lucía"));
        posteos.add(new Posteo(9L, "El legado cafetero", "Andrés"));
        posteos.add(new Posteo(10L, "Manos que cultivan", "Carmen"));
    }
    @Override
    public List<Posteo> findAll() {
        return posteos;
    }

    @Override
    public Posteo findById(Long id) {
        for (Posteo posteo : posteos){
            if (posteo.getId_posteo().equals(id)){
                return posteo;
            }
        }
        return null;
    }

    @Override
    public void save(Posteo posteo) {
        posteos.add(posteo);
    }
}
