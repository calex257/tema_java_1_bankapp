package com.alexc.bankapp.exceptions;

public class ClientExistsException extends BankException {

    public ClientExistsException(String clientName) {
        super("Client already exists: " + clientName);
    }
}
