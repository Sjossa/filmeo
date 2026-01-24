package com.example.filmeo.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.filmeo.model.entity.Film;
import com.example.filmeo.model.repo.FilmRepo;

@Service
public class FilmService {

    @Autowired
    private FilmRepo filmRepo;

    public List<Film> selectAll() {
        return filmRepo.findAll();
    }

    public List<Film> selectByyearsFilm(int year) {
        return filmRepo.findFilmsFromYearJPQL(year);
    }

}
