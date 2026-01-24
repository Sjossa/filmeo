package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.Watchlist;



public interface WatchlistRepo extends JpaRepository<Watchlist, Integer> {

}
