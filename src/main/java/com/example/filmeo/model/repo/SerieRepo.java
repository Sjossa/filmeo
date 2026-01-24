package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.Serie;

public interface SerieRepo extends JpaRepository<Serie, Integer> {

}
