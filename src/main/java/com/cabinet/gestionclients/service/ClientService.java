package com.cabinet.gestionclients.service;

import com.cabinet.gestionclients.model.Client;
import com.cabinet.gestionclients.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository repository;

    public ClientService(ClientRepository repository) {
        this.repository = repository;
    }

    public Client ajouter(Client client) {
        client.setId(null);
        return repository.save(client);
    }

    public List<Client> lister() {
        return repository.findAll();
    }

    public Client trouverParId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable : " + id));
    }

    public List<Client> rechercherParNom(String nom) {
        return repository.findByNomContainingIgnoreCase(nom);
    }

    public Client modifier(Long id, Client data) {
        Client client = trouverParId(id);
        client.setNom(data.getNom());
        client.setPrenom(data.getPrenom());
        client.setEmail(data.getEmail());
        client.setTelephone(data.getTelephone());
        client.setAdresse(data.getAdresse());
        return repository.save(client);
    }

    public void supprimer(Long id) {
        repository.delete(trouverParId(id));
    }
}
