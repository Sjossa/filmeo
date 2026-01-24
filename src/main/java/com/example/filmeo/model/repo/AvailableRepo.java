package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.sousentity.Available;

public interface AvailableRepo extends JpaRepository<Available, Integer> {

}
