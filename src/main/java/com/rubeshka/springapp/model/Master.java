package com.rubeshka.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Master {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //validation
    @NotBlank(message = "Имя мастера не может быть пустым")
    private String name;

    private String specialization;
//validation
    @Min(value = 0, message = "Опыт не может быть отрицательным")
    private Integer experience;

//one to many
    @OneToMany(mappedBy = "master", cascade = CascadeType.ALL)
    private List<BeautyService> services;
    //one to one
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id", referencedColumnName = "id")
    private MasterProfile profile;
}