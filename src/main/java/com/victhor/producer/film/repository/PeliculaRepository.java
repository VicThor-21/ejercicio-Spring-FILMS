package com.victhor.producer.film.repository;

import com.victhor.producer.film.Categoria;
import com.victhor.producer.film.entities.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    public List<Pelicula>  findByCategoria(@Param("categoria") Categoria categoria);


}
