package com.emsi.gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
public class GatewayHomeController {

    @GetMapping("/")
    public Mono<Map<String, Object>> home() {
        return Mono.just(Map.of(
                "service", "gateway",
                "status", "UP",
                "routes", List.of(
                        "/api/clients",
                        "/api/voitures",
                        "/service-client/api/clients",
                        "/service-voiture/api/voitures",
                        "/actuator/health"
                )
        ));
    }
}
