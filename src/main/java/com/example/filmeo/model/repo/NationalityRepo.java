package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.sousentity.Nationality;

public interface NationalityRepo extends JpaRepository<Nationality, Integer> {

}
