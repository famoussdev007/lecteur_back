package com.lecteur.audio.service.artiste.impl;

import com.lecteur.audio.dto.album.AlbumRequestDto;
import com.lecteur.audio.dto.album.AlbumReponseDto;
import com.lecteur.audio.entity.Artiste;
import com.lecteur.audio.exception.ResourceNotFoundException;
import com.lecteur.audio.mapper.chanson.ChansonMapper;
import com.lecteur.audio.repository.chanson.ChansonRepository;
import com.lecteur.audio.service.artiste.ArtisteService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
class ArtisteServiceImpl implements ArtisteService {

    private final ChansonMapper artisteMapper;
    private final ChansonRepository artisteRepository;

    @Override
    public AlbumReponseDto saveArtiste(AlbumRequestDto requestDTO) {
        if (artisteRepository.existsByEmail(requestDTO.getEmail())) {
            throw new IllegalArgumentException("Un artiste avec cet email existe déjà.");
        }


        Artiste artiste = artisteMapper.toEntity(requestDTO);
        Artiste savedArtiste = artisteRepository.save(artiste);
        return artisteMapper.toDto(savedArtiste);
    }

    @Override
    public AlbumReponseDto getArtisteById(Long id) {
        Artiste artiste = artisteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artiste introuvable avec l'ID : " + id));
        return artisteMapper.toDto(artiste);
    }

    @Override
    public AlbumReponseDto getArtisteByNom(String nom) {
        Artiste artiste = artisteRepository.findByNom(nom)
                .orElseThrow(() -> new ResourceNotFoundException("Artiste introuvable avec le nom : " + nom));
        return artisteMapper.toDto(artiste);
    }

    @Override
    public List<AlbumReponseDto> getAllArtiste() {
        return artisteRepository.findAll().stream()
                .map(artisteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AlbumReponseDto updateArtiste(Long id, AlbumRequestDto requestDTO) {
        Artiste existingArtiste = artisteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artiste introuvable avec l'ID : " + id));

        existingArtiste.setNom(requestDTO.getNom());
        existingArtiste.setPrenom(requestDTO.getPrenom());
        existingArtiste.setEmail(requestDTO.getEmail());

        // Note: Le matricule n'est généralement pas modifiable, on évite d'y toucher ici

        return artisteMapper.toDto(artisteRepository.save(existingArtiste));
    }

    @Override
    public void deleteArtiste(Long id) {
        if (!artisteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Impossible de supprimer. Artiste introuvable avec l'ID : " + id);
        }
        artisteRepository.deleteById(id);
    }
}