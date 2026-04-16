package com.alexc.bankapp.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Client implements Comparable<Client> {

    private String name;
    private String city;
    private Set<Account> accounts;

    public Client(String name) {
        this.name = name;
        this.accounts = new HashSet<>();
    }

    public Client(String name, String city) {
        this(name);
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Set<Account> getAccounts() {
        return Collections.unmodifiableSet(accounts);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(name, client.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public int compareTo(Client other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return "Client [name=" + name + ", city=" + city + ", accounts=" + accounts + "]";
    }
}
