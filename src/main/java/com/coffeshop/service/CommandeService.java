package com.coffeshop.service;

import com.coffeshop.dto.CommandeDTO;
import com.coffeshop.dto.CommandeItemDTO;
import com.coffeshop.entity.Commande;
import com.coffeshop.entity.CommandeItem;
import com.coffeshop.entity.Produit;
import com.coffeshop.repository.CommandeRepository;
import com.coffeshop.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommandeService implements ICommandeService {

    private final CommandeRepository commandeRepo;
    private final ProduitRepository produitRepo;
    private final IExternalService externalService;
    private final IClientService clientService;

    public CommandeService(CommandeRepository commandeRepo,
                           ProduitRepository produitRepo,
                           IExternalService externalService,
                           IClientService clientService) {
        this.commandeRepo = commandeRepo;
        this.produitRepo = produitRepo;
        this.externalService = externalService;
        this.clientService = clientService;
    }

    @Override
    public Commande createCommande(CommandeDTO dto) {
        double taux = externalService.getTauxChangeEURtoTND();
        clientService.findOrCreate(dto.getNom(), dto.getPrenom(), dto.getEmail());

        Commande commande = new Commande();
        commande.setNomClient(dto.getNom());
        commande.setPrenomClient(dto.getPrenom());
        commande.setEmail(dto.getEmail());
        commande.setTauxChange(taux);
        commande.setStatut("CONFIRMEE");

        List<CommandeItem> items = new ArrayList<>();
        double total = 0;

        for (CommandeItemDTO itemDto : dto.getItems()) {
            Produit produit = produitRepo.findById(itemDto.getProduitId())
                    .orElseThrow(() -> new RuntimeException("Produit introuvable : " + itemDto.getProduitId()));
            CommandeItem item = new CommandeItem();
            item.setProduit(produit);
            item.setQuantite(itemDto.getQuantite());
            item.setCommande(commande);
            items.add(item);
            total += produit.getPrix() * itemDto.getQuantite();
        }

        commande.setItems(items);
        commande.setTotal(total);
        return commandeRepo.save(commande);
    }

    @Override
    public Commande findById(int id) {
        return commandeRepo.findById(id).orElseThrow();
    }

    @Override
    public List<Commande> findAll() {
        return commandeRepo.findAll();
    }

    @Override
    public List<Commande> findByEmail(String email) {
        return commandeRepo.findByEmail(email);
    }

    @Override
    @Transactional
    public Commande updateCommande(int id, CommandeDTO dto) {
        Commande commande = commandeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande introuvable : " + id));

        // Mettre à jour les informations client
        commande.setNomClient(dto.getNom());
        commande.setPrenomClient(dto.getPrenom());
        commande.setEmail(dto.getEmail());

        // Vider la collection d'origine (conserver la référence PersistentBag)
        commande.getItems().clear();

        // Reconstruire les items
        List<CommandeItem> newItems = new ArrayList<>();
        double total = 0;

        for (CommandeItemDTO itemDto : dto.getItems()) {
            Produit produit = produitRepo.findById(itemDto.getProduitId())
                    .orElseThrow(() -> new RuntimeException("Produit introuvable : " + itemDto.getProduitId()));
            CommandeItem item = new CommandeItem();
            item.setProduit(produit);
            item.setQuantite(itemDto.getQuantite());
            item.setCommande(commande);
            newItems.add(item);
            total += produit.getPrix() * itemDto.getQuantite();
        }

        // Ajouter dans la collection d'origine (ne pas remplacer la référence)
        commande.getItems().addAll(newItems);
        commande.setTotal(total);

        return commandeRepo.save(commande);
    }
}