package com.victhor.producer.film.services;

import com.victhor.producer.film.Categoria;
import com.victhor.producer.film.entities.Pelicula;
import com.victhor.producer.film.repository.PeliculaRepository;
import com.victhor.producer.film.services.interfaces.PeliculaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PeliculaServiceImpl implements PeliculaService {

    @Autowired
    private PeliculaRepository repositorio;

    @Override
    public List<Pelicula> filtroCategoria(Categoria categoria) {
        log.info("[filtroCategoria]");
        log.debug("[categoria:{}]", categoria);

        if (categoria == null || categoria.toString().isEmpty()) {
            return repositorio.findAll();
        }
        return repositorio.findByCategoria(categoria);
    }

    @Override
    public void nuevaPelicula(Pelicula pelicula) {
        log.info("[nuevaPelicula]");
        log.debug("[pelicula:{}]", pelicula);
        try {
            repositorio.save(pelicula);
        }catch (Exception e) {
            log.error("[{}]", e.getMessage());
        }

    }
}
