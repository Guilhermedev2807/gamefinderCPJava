package com.example.hateoas.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_genre")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}