package com.emsi.voiture.services;

import com.emsi.voiture.models.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "service-client")
public interface ClientService {

    @GetMapping("/api/clients/{id}")
    Client clientById(@PathVariable("id") Long id);
}
