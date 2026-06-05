package com.lecteur.audio.dto.artiste;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArtisteReponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
}
