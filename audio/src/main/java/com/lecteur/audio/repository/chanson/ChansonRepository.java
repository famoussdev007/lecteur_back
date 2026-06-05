package com.lecteur.audio.repository.chanson;

import com.lecteur.audio.entity.Artiste;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChansonRepository extends JpaRepository<Artiste, Long> {
    Optional<Artiste> findById(String id);
    Optional<Artiste> findByEmail(String email);
    Optional<Artiste> findByNom(String nom);
    boolean existsByEmail(String email);
    boolean existsById(String id);
}
