package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.sousentity.FilmGenre;

public interface FilmGenreRepo extends JpaRepository<FilmGenre, Integer> {

}
