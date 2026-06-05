package com.lecteur.audio.controller.chanson;


import com.lecteur.audio.dto.album.AlbumReponseDto;
import com.lecteur.audio.dto.album.AlbumRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/etudiants")
@Tag(name = "Gestion des Artiste", description = "Endpoints pour la gestion des artistes")
public interface ChansonController {

    @PostMapping
    @Operation(summary = "Créer un nouvel artiste")
    ResponseEntity<AlbumReponseDto> createArtiste(@Valid @RequestBody AlbumRequestDto requestDTO);

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Artiste par son ID")
    ResponseEntity<AlbumReponseDto> getArtisteById(@PathVariable Long id);

    @GetMapping("/nom/{nom}")
    @Operation(summary = "Rechercher un Artiste par son nom")
    ResponseEntity<AlbumReponseDto> getArtisteByNom(@PathVariable String nom);

    @GetMapping
    @Operation(summary = "Lister tous les Artiste")
    ResponseEntity<List<AlbumReponseDto>> getAllArtiste();

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un Artiste existant")
    ResponseEntity<AlbumReponseDto> updateArtiste(@PathVariable Long id, @Valid @RequestBody AlbumRequestDto requestDTO);

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Artiste")
    ResponseEntity<Void> deleteArtiste(@PathVariable Long id);
}
