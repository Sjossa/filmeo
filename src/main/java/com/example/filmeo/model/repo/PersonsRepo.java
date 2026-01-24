package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.Persons;

public interface PersonsRepo extends JpaRepository<Persons, Integer> {

}
