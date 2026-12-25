package com.coffeshop.service;

import com.coffeshop.entity.Client;
import com.coffeshop.repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ClientService implements IClientService {

    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    @Override
    public Client findOrCreate(String nom, String prenom, String email) {
        Optional<Client> existing = repo.findByEmail(email);
        if (existing.isPresent()) return existing.get();
        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setEmail(email);
        c.setPointsFidelite(0);
        return repo.save(c);
    }
}