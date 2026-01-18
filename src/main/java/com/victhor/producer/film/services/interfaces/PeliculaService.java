package com.victhor.producer.film.services.interfaces;

import com.victhor.producer.film.Categoria;
import com.victhor.producer.film.entities.Pelicula;

import java.util.List;

public interface PeliculaService {

    public List<Pelicula> filtroCategoria(Categoria categoria);
    void nuevaPelicula(Pelicula pelicula);
}
