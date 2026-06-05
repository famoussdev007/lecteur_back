package com.lecteur.audio.controller.artiste.Impl;

import com.lecteur.audio.controller.artiste.ArtisteController;
import com.lecteur.audio.dto.album.AlbumReponseDto;
import com.lecteur.audio.dto.album.AlbumRequestDto;
import com.lecteur.audio.service.artiste.ArtisteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/artistes")
@RequiredArgsConstructor
public class ArtisteControllerImpl implements ArtisteController {

    private final ArtisteService artisteService;


    @Override
    public ResponseEntity<AlbumReponseDto> createArtiste(AlbumRequestDto requestDTO) {
        return new ResponseEntity<>(artisteService.saveArtiste(requestDTO), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<AlbumReponseDto> getArtisteById(Long id) {
        return ResponseEntity.ok(artisteService.getArtisteById(id));
    }

    @Override
    public ResponseEntity<AlbumReponseDto> getArtisteByNom(String nom) {
        return ResponseEntity.ok(artisteService.getArtisteByNom(nom));
    }

    @Override
    public ResponseEntity<List<AlbumReponseDto>> getAllArtiste() {
        return ResponseEntity.ok(artisteService.getAllArtiste());
    }

    @Override
    public ResponseEntity<AlbumReponseDto> updateArtiste(Long id, AlbumRequestDto requestDTO) {
        return ResponseEntity.ok(artisteService.updateArtiste(id, requestDTO));
    }

    @Override
    public ResponseEntity<Void> deleteArtiste(Long id) {
        artisteService.deleteArtiste(id);
        return ResponseEntity.noContent().build();
    }
}
