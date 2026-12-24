package com.coffeshop.dto;

import java.util.List;

public class CommandeDTO {
    private String nom;
    private String prenom;
    private String email;
    private List<CommandeItemDTO> items;

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<CommandeItemDTO> getItems() { return items; }
    public void setItems(List<CommandeItemDTO> items) { this.items = items; }
}