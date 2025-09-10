package com.example.demo.Repository;
import com.example.demo.Model.Posteo;
import java.util.List;

public interface IposteoRespository {
    List<Posteo> findAll();
    Posteo findById (Long id);
    void save (Posteo posteo);
}
