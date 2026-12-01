package com.emsi.voiture;

import com.emsi.voiture.entities.Voiture;
import com.emsi.voiture.repositories.VoitureRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class VoitureServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoitureServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseMySQL(VoitureRepository voitureRepository) {
        return args -> {
            if (voitureRepository.count() == 0) {
                voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", 1L));
                voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", 1L));
                voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", 2L));
            }
        };
    }
}
