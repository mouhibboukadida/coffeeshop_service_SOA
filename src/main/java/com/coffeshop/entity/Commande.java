package com.coffeshop.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "commande")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nomClient;
    private String prenomClient;
    private String email;
    private double total;
    private String devise = "TND";
    private double tauxChange;
    private String statut = "EN_ATTENTE";
    private LocalDateTime dateCommande = LocalDateTime.now();

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CommandeItem> items;

    public Commande() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }
    public String getPrenomClient() { return prenomClient; }
    public void setPrenomClient(String prenomClient) { this.prenomClient = prenomClient; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getDevise() { return devise; }
    public void setDevise(String devise) { this.devise = devise; }
    public double getTauxChange() { return tauxChange; }
    public void setTauxChange(double tauxChange) { this.tauxChange = tauxChange; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public LocalDateTime getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDateTime dateCommande) { this.dateCommande = dateCommande; }
    public List<CommandeItem> getItems() { return items; }
    public void setItems(List<CommandeItem> items) {
        this.items = items;
        if (items != null) items.forEach(i -> i.setCommande(this));
    }
}