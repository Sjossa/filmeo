package com.example.filmeo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.filmeo.model.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}
