package com.example.demo.Model;

public class Posteo {
    private Long id_posteo;
    private String titulo;
    private  String autor;

    public Posteo() {
    }

    public Posteo(long id_posteo, String titulo, String autor) {
        this.id_posteo = id_posteo;
        this.titulo = titulo;
        this.autor = autor;
    }

    public Long getId_posteo() {
        return id_posteo;
    }

    public void setId_posteo(Long id_posteo) {
        this.id_posteo = id_posteo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
