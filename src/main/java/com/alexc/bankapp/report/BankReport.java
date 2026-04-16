package com.alexc.bankapp.report;

import com.alexc.bankapp.model.Account;
import com.alexc.bankapp.model.CheckingAccount;
import com.alexc.bankapp.model.Client;
import com.alexc.bankapp.model.Bank;

import java.util.*;

public class BankReport {

    public int getNumberOfClients(Bank bank) {
        return bank.getClients().size();
    }

    public int getNumberOfAccounts(Bank bank) {
        int count = 0;
        for (Client client : bank.getClients()) {
            count += client.getAccounts().size();
        }
        return count;
    }

    public SortedSet<Client> getClientsSorted(Bank bank) {
        return new TreeSet<>(bank.getClients());
    }

    public double getTotalSumInAccounts(Bank bank) {
        double total = 0;
        for (Client client : bank.getClients()) {
            for (Account account : client.getAccounts()) {
                total += account.getBalance();
            }
        }
        return total;
    }

    public SortedSet<Account> getAccountsSortedBySum(Bank bank) {
        SortedSet<Account> sortedAccounts = new TreeSet<>(Comparator.comparingDouble(Account::getBalance));
        for (Client client : bank.getClients()) {
            sortedAccounts.addAll(client.getAccounts());
        }
        return sortedAccounts;
    }

    public double getBankCreditSum(Bank bank) {
        double creditSum = 0;
        for (Client client : bank.getClients()) {
            for (Account account : client.getAccounts()) {
                if (account instanceof CheckingAccount && account.getBalance() < 0) {
                    creditSum += Math.abs(account.getBalance());
                }
            }
        }
        return creditSum;
    }

    public Map<Client, Collection<Account>> getCustomerAccounts(Bank bank) {
        Map<Client, Collection<Account>> map = new HashMap<>();
        for (Client client : bank.getClients()) {
            map.put(client, client.getAccounts());
        }
        return map;
    }

    public Map<String, List<Client>> getClientsByCity(Bank bank) {
        Map<String, List<Client>> map = new TreeMap<>();
        for (Client client : bank.getClients()) {
            String city = client.getCity();
            if (city != null) {
                map.computeIfAbsent(city, k -> new ArrayList<>()).add(client);
            }
        }
        return map;
    }
}
