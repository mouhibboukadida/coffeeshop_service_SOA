package com.coffeshop.controller;

import com.coffeshop.entity.Produit;
import com.coffeshop.service.IProduitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final IProduitService service;

    public ProduitController(IProduitService service) {
        this.service = service;
    }

    @GetMapping
    public List<Produit> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Produit findById(@PathVariable int id) { return service.findById(id); }

    @PostMapping
    public Produit create(@RequestBody Produit p) { return service.save(p); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) { service.delete(id); }
}