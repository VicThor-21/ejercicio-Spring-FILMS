package com.victhor.producer.film.entities;

import com.victhor.producer.film.Categoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="PELICULA")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID")
    private Long id;

    @Column(name="TITULO")
    private String titulo;
    @Column(name="DIRECTOR")
    private String director;
    @Column(name="ANIO")
    private int anio;
    @Enumerated(EnumType.STRING)
    @Column(name="CATEGORIA")
    private Categoria categoria;
}
