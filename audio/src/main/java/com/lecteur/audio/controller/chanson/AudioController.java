package com.lecteur.audio.controller.chanson;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/artiste")
@RequiredArgsConstructor
public class AudioController {

    @GetMapping("/welcome")
    public String Welcome() {
        return "Bienvenue sur le lecteur de musique";
    }
}
