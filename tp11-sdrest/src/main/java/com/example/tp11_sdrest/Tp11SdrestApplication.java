package com.example.tp11_sdrest;

import com.example.tp11_sdrest.entity.Client;
import com.example.tp11_sdrest.entity.Compte;
import com.example.tp11_sdrest.entity.TypeCompte;
import com.example.tp11_sdrest.repository.ClientRepository;
import com.example.tp11_sdrest.repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;
import java.util.List;

@SpringBootApplication
public class Tp11SdrestApplication {
    public static void main(String[] args) {
        SpringApplication.run(Tp11SdrestApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository, RepositoryRestConfiguration restConfig){
        return args -> {
            restConfig.exposeIdsFor(Compte.class, Client.class);

            Client c1 = clientRepository.save(new Client(null, "Alice", "alice@mail.com", null));
            Client c2 = clientRepository.save(new Client(null, "Bob", "bob@mail.com", null));

            Compte cp1 = new Compte(null, 1000.0, new Date(), TypeCompte.COURANT);
            cp1.setClient(c1);
            Compte cp2 = new Compte(null, 2000.0, new Date(), TypeCompte.EPARGNE);
            cp2.setClient(c1);
            Compte cp3 = new Compte(null, 500.0, new Date(), TypeCompte.COURANT);
            cp3.setClient(c2);

            compteRepository.saveAll(List.of(cp1, cp2, cp3));
        };
    }}
