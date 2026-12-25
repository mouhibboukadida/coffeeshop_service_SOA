package com.coffeshop.service;

import com.coffeshop.dto.CommandeDTO;
import com.coffeshop.dto.CommandeItemDTO;
import com.coffeshop.entity.Commande;
import com.coffeshop.entity.CommandeItem;
import com.coffeshop.entity.Produit;
import com.coffeshop.repository.CommandeRepository;
import com.coffeshop.repository.ProduitRepository;
import org.springframework.stereotype.Service;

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
}