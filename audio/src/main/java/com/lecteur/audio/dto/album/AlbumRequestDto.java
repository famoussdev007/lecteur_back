package com.lecteur.audio.dto.album;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Modèle requis pour la création ou modification d'un Album")
public class AlbumRequestDto {
    @NotBlank(message = "Le nom est obligatoire")
    @Schema(example = "No LAB", description = "titre de l'album")
    private String nom;

    @Past(message = "La date de sortie de l'album")
    @Schema(example = "2000-05-15")
    private LocalDate dateSortie;

}
