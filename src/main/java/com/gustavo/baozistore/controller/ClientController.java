package com.gustavo.baozistore.controller;


import com.gustavo.baozistore.entity.Client;
import com.gustavo.baozistore.entity.Product;
import com.gustavo.baozistore.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
public class ClientController {

    @Autowired
    private ClientRepository clientRepository;

    @GetMapping("/clients")
    public List<Client> getAllClients(){
        return clientRepository.findAll();
    }

    @GetMapping("/clients/{id}")
    public Optional<Client> getProductId(@PathVariable Long id){
        return clientRepository.findById(id);
    }

    @PostMapping("/clients")
    public Client saveClient(@RequestBody Client client){
        client.setClienteDesde(LocalDate.now());
        return clientRepository.save(client);
    }

    @DeleteMapping("/clients/{id}")
    public void deleteClient(@PathVariable Long id){
        clientRepository.deleteById(id);
    }

    @PutMapping("/clients/{id}")
    public Client updateClient(@PathVariable Long id,@RequestBody Client updateClient){
        Client client = clientRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        client.setName(updateClient.getName());
        return clientRepository.save(client);
    }
}
