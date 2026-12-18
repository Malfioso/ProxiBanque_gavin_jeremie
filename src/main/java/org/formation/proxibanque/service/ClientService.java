package org.formation.proxibanque.service;

import org.formation.proxibanque.entity.Client;

import java.util.List;

public interface ClientService {
    List<Client> findAll();
}
