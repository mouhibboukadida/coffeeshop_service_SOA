package com.coffeshop.service;

import com.coffeshop.entity.Produit;
import com.coffeshop.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProduitService implements IProduitService {

    private final ProduitRepository repo;

    public ProduitService(ProduitRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Produit> findAll() { return repo.findAll(); }

    @Override
    public Produit findById(int id) { return repo.findById(id).orElseThrow(); }

    @Override
    public Produit save(Produit p) { return repo.save(p); }

    @Override
    public void delete(int id) { repo.deleteById(id); }
}