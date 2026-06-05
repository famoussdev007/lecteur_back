package com.lecteur.audio.mapper.artiste;

import com.lecteur.audio.dto.album.AlbumReponseDto;
import com.lecteur.audio.dto.album.AlbumRequestDto;
import com.lecteur.audio.entity.Artiste;
import org.springframework.stereotype.Component;

@Component
public class ArtisteMapper {

    public Artiste toEntity(AlbumRequestDto dto) {
        if (dto == null) return null;
        return Artiste.builder()
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .email(dto.getEmail())
                .build();
    }
    public AlbumReponseDto toDto(Artiste entity) {
        if (entity == null) return null;
        return AlbumReponseDto.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .email(entity.getEmail())
                .build();
    }

}
