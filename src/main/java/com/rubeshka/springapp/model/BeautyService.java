package com.rubeshka.springapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class BeautyService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;

    @ManyToOne // Много услуг могут принадлежать одному мастеру
    @JoinColumn(name = "master_id")
    @JsonIgnore // Чтобы не было бесконечного цикла в JSON
    private Master master;
}

