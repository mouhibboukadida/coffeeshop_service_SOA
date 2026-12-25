package com.coffeshop.service;

import com.coffeshop.entity.Client;

public interface IClientService {
    Client findOrCreate(String nom, String prenom, String email);
}