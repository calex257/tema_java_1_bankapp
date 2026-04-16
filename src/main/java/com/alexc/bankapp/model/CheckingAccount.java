package com.alexc.bankapp.model;

import com.alexc.bankapp.exceptions.OverdraftLimitExceededException;

public class CheckingAccount extends AbstractAccount {

    private double overdraft;

    public CheckingAccount(double balance, double overdraft) {
        super(balance);
        this.overdraft = overdraft;
    }

    public double getOverdraft() {
        return overdraft;
    }

    @Override
    public void withdraw(double amount) throws OverdraftLimitExceededException {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > getBalance() + overdraft) {
            throw new OverdraftLimitExceededException(getId(), getBalance(), amount, overdraft);
        }
        setBalance(getBalance() - amount);
    }
}
