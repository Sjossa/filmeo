package com.example.filmeo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.filmeo.model.entity.Film;
import com.example.filmeo.model.service.FilmService;
import com.example.filmeo.model.service.SerieService;

import lombok.Data;

@Controller
@Data
public class BaseController {

    private final FilmService filmService;
    private final SerieService serieService;

    public BaseController(FilmService filmService, SerieService serieService) {
        this.filmService = filmService;
        this.serieService = serieService;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Film> films = filmService.selectAll();
        List<Film> films2 = filmService.selectByyearsFilm(2025);

        
        // List<Serie> series = serieService.selectAll();
        model.addAttribute("films", films);
        model.addAttribute("films2", films2);
        // model.addAttribute("series", series);
        model.addAttribute("content", "pages/home");

        return "index";
    }

}
