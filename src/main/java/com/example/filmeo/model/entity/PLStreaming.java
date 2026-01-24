package com.example.filmeo.model.entity;

import java.util.List;

import com.example.filmeo.model.entity.sousentity.Available;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class PLStreaming {

    @Id
    private int id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private String url;

    @OneToMany(mappedBy = "pl_streaming")
    private List<Available> availables;

}
