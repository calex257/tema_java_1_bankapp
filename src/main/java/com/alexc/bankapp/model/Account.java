package com.alexc.bankapp.model;

import com.alexc.bankapp.exceptions.NotEnoughFundsException;

public interface Account {

    double getBalance();

    void deposit(double amount);

    void withdraw(double amount) throws NotEnoughFundsException;
}
