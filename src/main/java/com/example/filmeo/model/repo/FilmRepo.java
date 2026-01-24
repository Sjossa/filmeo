package com.example.filmeo.model.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.filmeo.model.entity.Film;

public interface FilmRepo extends JpaRepository<Film, Integer> {

    @Query("SELECT f FROM Film f ORDER BY f.releaseYear DESC")
    List<Film> findFilmsFromYearJPQL(@Param("year") int year);
}
