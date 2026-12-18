package org.formation.proxibanque.repository;

import org.formation.proxibanque.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

//the compilator will create an access for the data
public interface ClientRepository extends JpaRepository<Client, Long> {}
