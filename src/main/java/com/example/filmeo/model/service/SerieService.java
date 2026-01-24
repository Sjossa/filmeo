package com.example.filmeo.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.filmeo.model.entity.Serie;
import com.example.filmeo.model.repo.SerieRepo;

@Service
public class SerieService {

    @Autowired
    private SerieRepo serieRepo;

    public List<Serie> selectAll() {
        return serieRepo.findAll();
    }
}
