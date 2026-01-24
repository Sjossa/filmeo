package com.example.filmeo.model.entity.sousentity;

import java.util.List;

import com.example.filmeo.model.entity.Film;
import com.example.filmeo.model.entity.Persons;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Nationality {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToMany(mappedBy = "nationality")
    private List<Persons> persons;

    @OneToMany(mappedBy = "nationality")
    private List<Film> films;
}
