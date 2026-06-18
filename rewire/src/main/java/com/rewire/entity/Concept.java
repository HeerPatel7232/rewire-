package com.rewire.entity;

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GeneratedType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Concept{

    @Id
    @GeneratedValue(strategy = GeneratedType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    private Integer strength = 0;
}