package com.example.filmeo.controller;


import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.filmeo.model.entity.Film;
import com.example.filmeo.model.entity.Serie;
import com.example.filmeo.model.service.FilmService;
import com.example.filmeo.model.service.SerieService;

@Controller
@RequestMapping("/films")
public class FilmController {

    private final FilmService filmService;
    private final SerieService serieService; // <- on le stocke ici

    // On injecte les deux services via le constructeur
    public FilmController(FilmService filmService, SerieService serieService) {
        this.filmService = filmService;
        this.serieService = serieService;
    }

    @GetMapping
    public String listFilm(Model model) {
        List<Film> films = filmService.selectAll();
        List<Serie> series = serieService.selectAll(); // <- utiliser l'attribut stocké
        model.addAttribute("films", films);
        model.addAttribute("series", series); // <- si tu veux les passer à la vue
        model.addAttribute("content", "home");

        return "index";
    }
}
