package com.lecteur.audio.dto.artiste;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Modèle requis pour la création ou modification d'un Artiste")
public class ArtisteRequestDto {
    @NotBlank(message = "Le nom est obligatoire")
    @Schema(example = "Diallo", description = "Nom de l'étudiant")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Schema(example = "Salamata", description = "Prénom de l'étudiant")
    private String prenom;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format de l'email invalide")
    @Schema(example = "salamata.diallo@example.com")
    private String email;

}
