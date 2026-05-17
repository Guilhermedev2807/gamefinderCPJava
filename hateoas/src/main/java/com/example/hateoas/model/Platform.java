package com.example.hateoas.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_platform")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Platform {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
