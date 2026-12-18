package org.formation.proxibanque.controller;

import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.entity.Client;
import org.formation.proxibanque.service.ClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;
    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }
}
