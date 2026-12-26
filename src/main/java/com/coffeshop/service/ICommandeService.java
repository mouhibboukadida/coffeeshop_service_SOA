package com.coffeshop.service;

import com.coffeshop.dto.CommandeDTO;
import com.coffeshop.entity.Commande;
import java.util.List;

public interface ICommandeService {
    Commande createCommande(CommandeDTO dto);
    Commande updateCommande(int id, CommandeDTO dto);
    Commande findById(int id);
    List<Commande> findAll();
    List<Commande> findByEmail(String email);
}