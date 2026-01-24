package com.example.filmeo.model.entity;

import java.util.List;

import com.example.filmeo.model.entity.sousentity.Available;
import com.example.filmeo.model.entity.sousentity.FilmGenre;
import com.example.filmeo.model.entity.sousentity.Nationality;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "films")
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String cover;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false)
    private int releaseYear;

    @Column(nullable = false)
    private int durationMinutes;

    @OneToMany(mappedBy = "film")
    private List<Review> reviews;

    @OneToMany(mappedBy = "film")
    private List<FilmGenre> filmGenres;

    @OneToMany(mappedBy = "film")
    private List<Available> availables;

    @ManyToOne
    private Nationality nationality;

    @ManyToMany
    @JoinTable(name = "film_actors", joinColumns = @JoinColumn(name = "film_id"), inverseJoinColumns = @JoinColumn(name = "person_id"))
    private List<Persons> actors;

    @ManyToMany
    @JoinTable(name = "film_directors", joinColumns = @JoinColumn(name = "film_id"), inverseJoinColumns = @JoinColumn(name = "person_id"))
    private List<Persons> directors;

}
