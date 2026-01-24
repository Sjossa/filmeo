package com.example.filmeo.model.entity;

import java.time.LocalDate;
import java.util.List;

import com.example.filmeo.model.entity.sousentity.Nationality;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Persons {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private LocalDate birthDate;

    @ManyToOne
    private Nationality nationality;

    @ManyToMany(mappedBy = "actors")
    private List<Film> actedFilms;

    @ManyToMany(mappedBy = "directors")
    private List<Film> directedFilms;

}
