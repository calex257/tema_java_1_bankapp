package com.alexc.bankapp.model;

import com.alexc.bankapp.exceptions.NotEnoughFundsException;

public class SavingAccount extends AbstractAccount {

    public SavingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) throws NotEnoughFundsException {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > getBalance()) {
            throw new NotEnoughFundsException(getId(), getBalance(), amount);
        }
        setBalance(getBalance() - amount);
    }
}
