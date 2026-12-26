package com.coffeshop.controller;

import com.coffeshop.dto.CommandeDTO;
import com.coffeshop.entity.Commande;
import com.coffeshop.service.ICommandeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final ICommandeService service;

    public CommandeController(ICommandeService service) {
        this.service = service;
    }

    @PostMapping
    public Commande create(@RequestBody CommandeDTO dto) {
        return service.createCommande(dto);
    }

    @GetMapping
    public List<Commande> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Commande findById(@PathVariable int id) { return service.findById(id); }

    @GetMapping("/client/{email}")
    public List<Commande> findByEmail(@PathVariable String email) {
        return service.findByEmail(email);
    }
    @PutMapping("/{id}")
    public Commande update(@PathVariable int id, @RequestBody CommandeDTO dto) {
        return service.updateCommande(id, dto);
    }
}