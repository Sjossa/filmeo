package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.Genre;

public interface GenreRepo extends JpaRepository<Genre, Integer> {

}
