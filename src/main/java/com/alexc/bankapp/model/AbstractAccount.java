package com.alexc.bankapp.model;

import com.alexc.bankapp.exceptions.NotEnoughFundsException;

public abstract class AbstractAccount implements Account {

    private static int nextId = 1;

    private int id;
    private double balance;

    public AbstractAccount(double balance) {
        this.id = nextId++;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public void deposit(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.balance += amount;
    }

    @Override
    public void withdraw(double amount) throws NotEnoughFundsException {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            throw new NotEnoughFundsException(id, balance, amount);
        }
        this.balance -= amount;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [id=" + id + ", balance=" + balance + "]";
    }
}
