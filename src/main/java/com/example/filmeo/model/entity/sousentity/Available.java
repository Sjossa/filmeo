package com.example.filmeo.model.entity.sousentity;

import com.example.filmeo.model.entity.Film;
import com.example.filmeo.model.entity.PLStreaming;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Available {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private PLStreaming pl_streaming;

    @ManyToOne
    private Film film;

    @Column(nullable = false)
    private boolean available;
}
