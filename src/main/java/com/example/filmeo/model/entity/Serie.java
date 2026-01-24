package com.example.filmeo.model.entity;

import java.util.List;

import com.example.filmeo.model.entity.sousentity.SerieGenre;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "series")
public class Serie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false)
    private int start_year;

    @Column(nullable = true)
    private Integer end_year;

    @Column(nullable = false)
    private int durationMinutes;

    @OneToMany(mappedBy = "serie")
    private List<Review> reviews;

    @OneToMany(mappedBy = "serie")
    private List<SerieGenre> serieGenres;

}
