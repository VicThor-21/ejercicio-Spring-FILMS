package com.victhor.producer.film.controllers;

import com.victhor.producer.film.Categoria;
import com.victhor.producer.film.entities.Pelicula;
import com.victhor.producer.film.services.interfaces.PeliculaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/peliculas")
@Slf4j
public class GestionPeliculasController {

    @Autowired
    PeliculaService servicio;

    @GetMapping
    public String gestionPeliculas(@RequestParam(required = false) Categoria categoria, Model model) {
        log.info("[gestionPeliculas]");

        //List<Pelicula> peliculas = servicio.listadoPeliculas();
        List<Pelicula> peliculas = servicio.filtroCategoria(categoria);
        model.addAttribute("peliculas", peliculas);
        model.addAttribute("categorias", Categoria.values());

        return "t_peliculas";
    }

    @PostMapping
    public String guardarPelicula(Pelicula pelicula, Model model) {
        log.info("[guardarPelicula]");

        servicio.nuevaPelicula(pelicula);
        return "redirect:/peliculas";
    }
}
