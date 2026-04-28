package com.rubeshka.springapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*; // Импортирует всё нужное для базы сразу
import lombok.Data;

@Entity
@Data
public class MasterProfile {
    @Id // Теперь он будет из правильного пакета jakarta.persistence
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;
    private String facebookUrl;

    @OneToOne(mappedBy = "profile")
    @JsonIgnore
    private Master master;
}
