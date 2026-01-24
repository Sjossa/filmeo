package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.Review;

public interface ReviewRepo extends JpaRepository<Review, Integer> {

}
