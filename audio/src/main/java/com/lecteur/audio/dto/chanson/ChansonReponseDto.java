package com.lecteur.audio.dto.chanson;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChansonReponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
}
