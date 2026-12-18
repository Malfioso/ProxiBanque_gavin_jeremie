package org.formation.proxibanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//entity Client, that class will be translate by JPA to create the database Client with its field
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Client {
    @Id
    @GeneratedValue
    private long id;
    private String nom, prenom, adresse, codePostal, ville, telephone;

    Client(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }
}
