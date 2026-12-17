package com.pet_project.my_data_library.persistence.entity;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@ToString
public class Game extends BaseEntity {
    private String studio;
}