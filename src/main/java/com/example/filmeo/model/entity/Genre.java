// Genre.java
package com.example.filmeo.model.entity;

import java.util.List;

import com.example.filmeo.model.entity.sousentity.FilmGenre;
import com.example.filmeo.model.entity.sousentity.SerieGenre;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Genre {

    @Id
    private int id;

    @Column(nullable = false, length = 50)
    private String name;

    @OneToMany(mappedBy = "genre")
    private List<SerieGenre> serieGenres;

    @OneToMany(mappedBy = "genre")
    private List<FilmGenre> filmGenres;
}
