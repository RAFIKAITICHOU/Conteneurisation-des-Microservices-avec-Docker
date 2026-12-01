package com.emsi.voiture.controllers;

import com.emsi.voiture.entities.Voiture;
import com.emsi.voiture.repositories.VoitureRepository;
import com.emsi.voiture.services.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class VoitureController {

    private final VoitureRepository voitureRepository;
    private final ClientService clientService;

    public VoitureController(VoitureRepository voitureRepository, ClientService clientService) {
        this.voitureRepository = voitureRepository;
        this.clientService = clientService;
    }

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "service", "service-voiture",
                "status", "UP",
                "endpoints", List.of("/api/voitures", "/api/voitures/{id}", "/api/voitures/client/{clientId}", "/actuator/health")
        );
    }

    @GetMapping("/api/voitures")
    public List<Voiture> findAll() {
        List<Voiture> voitures = voitureRepository.findAll();
        voitures.forEach(this::enrichWithClient);
        return voitures;
    }

    @GetMapping("/api/voitures/{id}")
    public ResponseEntity<Voiture> findById(@PathVariable Long id) {
        return voitureRepository.findById(id)
                .map(voiture -> {
                    enrichWithClient(voiture);
                    return ResponseEntity.ok(voiture);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/api/voitures/client/{clientId}")
    public List<Voiture> findByClient(@PathVariable Long clientId) {
        List<Voiture> voitures = voitureRepository.findByIdClient(clientId);
        voitures.forEach(this::enrichWithClient);
        return voitures;
    }

    @PostMapping("/api/voitures")
    public Voiture save(@RequestBody Voiture voiture) {
        return voitureRepository.save(voiture);
    }

    private void enrichWithClient(Voiture voiture) {
        if (voiture.getIdClient() != null) {
            try {
                voiture.setClient(clientService.clientById(voiture.getIdClient()));
            } catch (Exception ignored) {
                // Client service may be unavailable transiently
            }
        }
    }
}
