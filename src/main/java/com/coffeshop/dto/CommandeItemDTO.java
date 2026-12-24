package com.coffeshop.dto;

public class CommandeItemDTO {
    private int produitId;
    private int quantite;

    public int getProduitId() { return produitId; }
    public void setProduitId(int produitId) { this.produitId = produitId; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}