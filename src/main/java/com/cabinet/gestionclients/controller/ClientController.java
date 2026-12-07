package com.cabinet.gestionclients.controller;

import com.cabinet.gestionclients.model.Client;
import com.cabinet.gestionclients.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Client ajouter(@Valid @RequestBody Client client) {
        return service.ajouter(client);
    }

    @GetMapping
    public List<Client> lister() {
        return service.lister();
    }

    @GetMapping("/search")
    public List<Client> rechercher(@RequestParam String nom) {
        return service.rechercherParNom(nom);
    }

    @GetMapping("/{id}")
    public Client consulter(@PathVariable Long id) {
        return service.trouverParId(id);
    }

    @PutMapping("/{id}")
    public Client modifier(@PathVariable Long id, @Valid @RequestBody Client client) {
        return service.modifier(id, client);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }
}
