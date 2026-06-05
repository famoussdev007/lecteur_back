package com.lecteur.audio.dto.album;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlbumReponseDto {
    private Long id;
    private String titre;
    private LocalDate dateSortie;
}
