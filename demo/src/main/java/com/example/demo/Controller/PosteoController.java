package com.example.demo.Controller;


import com.example.demo.Model.Posteo;
import com.example.demo.Service.PosteoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posteo")
public class PosteoController {
    PosteoService posteoService;

    @Autowired
    public PosteoController(PosteoService posteoService){
        this.posteoService = posteoService;
    }
    @GetMapping
    public List<Posteo> listaPosteo(){
        return posteoService.obtenerTodos();
    }
    @GetMapping("/id")
    public Posteo obtenerPorId(@PathVariable Long id){
        return posteoService.obtenerPorId(id);
    }
    @PostMapping("/crear")
    public ResponseEntity<String> guardarPosteo(@RequestBody Posteo posteo){
        posteoService.guardarPosteo(posteo);
        return ResponseEntity.ok("Posteo Agregado con exito");
    }
}
