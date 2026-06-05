package com.lecteur.audio.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chanson")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chanson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private Integer duree;
}
