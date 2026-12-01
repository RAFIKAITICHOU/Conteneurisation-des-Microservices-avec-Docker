package com.emsi.client.controllers;

import com.emsi.client.entities.Client;
import com.emsi.client.repositories.ClientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class ClientController {

    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "service", "service-client",
                "status", "UP",
                "endpoints", List.of("/api/clients", "/api/clients/{id}", "/actuator/health")
        );
    }

    @GetMapping("/api/clients")
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @GetMapping("/api/clients/{id}")
    public ResponseEntity<Client> findById(@PathVariable Long id) {
        return clientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/clients")
    public Client save(@RequestBody Client client) {
        return clientRepository.save(client);
    }
}
