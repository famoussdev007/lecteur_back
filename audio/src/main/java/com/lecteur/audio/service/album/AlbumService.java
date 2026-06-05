package com.lecteur.audio.service.album;

import com.lecteur.audio.dto.album.AlbumReponseDto;
import com.lecteur.audio.dto.album.AlbumRequestDto;

import java.util.List;

public interface AlbumService {
    AlbumReponseDto saveArtiste(AlbumRequestDto requestDTO);
    AlbumReponseDto getArtisteById(Long id);
    AlbumReponseDto getArtisteByNom(String nom);
    List<AlbumReponseDto> getAllArtiste();
    AlbumReponseDto updateArtiste(Long id, AlbumRequestDto requestDTO);
    void deleteArtiste(Long id);
}
