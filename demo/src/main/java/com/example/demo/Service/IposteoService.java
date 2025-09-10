package com.example.demo.Service;

import com.example.demo.Model.Posteo;

import java.util.List;

public interface IposteoService {
    List<Posteo> obtenerTodos();
    Posteo obtenerPorId(Long id);
    void guardarPosteo(Posteo posteo);
}
