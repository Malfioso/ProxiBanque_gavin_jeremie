package org.formation.proxibanque.config;

import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.entity.Client;
import org.formation.proxibanque.repository.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//section generé par IA pour tester le CRUD
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ClientRepository clientRepository;

    @Override
    public void run(String... args) {
        clientRepository.saveAll(List.of(
                client("Martin", "Paul", "12 rue de la Paix", "75002", "Paris", "0612345678"),
                client("Durand", "Sophie", "5 avenue Jean Jaurès", "69007", "Lyon", "0698765432"),
                client("Petit", "Lucas", "8 place du Marché", "01000", "Bourg-en-Bresse", "0474123456"),
                client("Rossi", "Giulia", "3 cours Napoléon", "20000", "Ajaccio", "+33495123456")
        ));
    }

    private static Client client(String nom, String prenom, String adresse,
                                 String codePostal, String ville, String telephone) {
        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setAdresse(adresse);
        c.setCodePostal(codePostal);
        c.setVille(ville);
        c.setTelephone(telephone);
        return c;
    }
}
