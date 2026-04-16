package com.alexc.bankapp.model;

import com.alexc.bankapp.exceptions.ClientExistsException;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Bank {

    private String name;
    private Set<Client> clients;

    public Bank(String name) {
        this.name = name;
        this.clients = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void addClient(Client client) throws ClientExistsException {
        if (!clients.add(client)) {
            throw new ClientExistsException(client.getName());
        }
    }

    public Set<Client> getClients() {
        return Collections.unmodifiableSet(clients);
    }

    @Override
    public String toString() {
        return "Bank [name=" + name + ", clients=" + clients.size() + "]";
    }
}
