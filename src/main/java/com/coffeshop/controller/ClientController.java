package com.coffeshop.controller;

import com.coffeshop.entity.Client;
import com.coffeshop.service.IClientService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService service;

    public ClientController(IClientService service) {
        this.service = service;
    }

    @PostMapping
    public Client create(@RequestBody Client c) {
        return service.findOrCreate(c.getNom(), c.getPrenom(), c.getEmail());
    }
}