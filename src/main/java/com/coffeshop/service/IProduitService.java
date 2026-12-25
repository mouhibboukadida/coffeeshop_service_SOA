package com.coffeshop.service;

import com.coffeshop.entity.Produit;
import java.util.List;

public interface IProduitService {
    List<Produit> findAll();
    Produit findById(int id);
    Produit save(Produit p);
    void delete(int id);
}