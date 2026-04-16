package com.alexc.bankapp.report;

import com.alexc.bankapp.model.*;
import com.alexc.bankapp.exceptions.ClientExistsException;
import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

public class BankReportStreamsTest {

    private Bank bank;
    private BankReportStreams report;
    private Client alice;
    private Client bob;
    private Client charlie;

    @Before
    public void setUp() throws ClientExistsException {
        bank = new Bank("Test Bank");
        report = new BankReportStreams();

        alice = new Client("Alice", "Bucharest");
        alice.addAccount(new SavingAccount(1000));
        alice.addAccount(new CheckingAccount(500, 200));

        bob = new Client("Bob", "Cluj");
        bob.addAccount(new SavingAccount(2000));
        bob.addAccount(new CheckingAccount(-100, 500));

        charlie = new Client("Charlie", "Bucharest");
        charlie.addAccount(new SavingAccount(3000));

        bank.addClient(alice);
        bank.addClient(bob);
        bank.addClient(charlie);
    }

    @Test
    public void testGetNumberOfClients() {
        assertEquals(3, report.getNumberOfClients(bank));
    }

    @Test
    public void testGetNumberOfAccounts() {
        assertEquals(5, report.getNumberOfAccounts(bank));
    }

    @Test
    public void testGetClientsSorted() {
        SortedSet<Client> sorted = report.getClientsSorted(bank);
        Iterator<Client> it = sorted.iterator();
        assertEquals("Alice", it.next().getName());
        assertEquals("Bob", it.next().getName());
        assertEquals("Charlie", it.next().getName());
    }

    @Test
    public void testGetTotalSumInAccounts() {
        double total = report.getTotalSumInAccounts(bank);
        assertEquals(6400.0, total, 0.01);
    }

    @Test
    public void testGetAccountsSortedBySum() {
        SortedSet<Account> sorted = report.getAccountsSortedBySum(bank);
        double previousBalance = Double.NEGATIVE_INFINITY;
        for (Account account : sorted) {
            assertTrue(account.getBalance() >= previousBalance);
            previousBalance = account.getBalance();
        }
    }

    @Test
    public void testGetBankCreditSum() {
        double creditSum = report.getBankCreditSum(bank);
        assertEquals(100.0, creditSum, 0.01);
    }

    @Test
    public void testGetCustomerAccounts() {
        Map<Client, Collection<Account>> map = report.getCustomerAccounts(bank);
        assertEquals(3, map.size());
        assertEquals(2, map.get(alice).size());
        assertEquals(2, map.get(bob).size());
        assertEquals(1, map.get(charlie).size());
    }

    @Test
    public void testGetClientsByCity() {
        Map<String, List<Client>> map = report.getClientsByCity(bank);
        assertEquals(2, map.size());
        assertTrue(map.containsKey("Bucharest"));
        assertTrue(map.containsKey("Cluj"));
        assertEquals(2, map.get("Bucharest").size());
        assertEquals(1, map.get("Cluj").size());
    }

    @Test
    public void testGetClientsByCitySortedByKey() {
        Map<String, List<Client>> map = report.getClientsByCity(bank);
        List<String> keys = new ArrayList<>(map.keySet());
        assertEquals("Bucharest", keys.get(0));
        assertEquals("Cluj", keys.get(1));
    }

    @Test
    public void testEmptyBank() {
        Bank emptyBank = new Bank("Empty");
        assertEquals(0, report.getNumberOfClients(emptyBank));
        assertEquals(0, report.getNumberOfAccounts(emptyBank));
        assertEquals(0.0, report.getTotalSumInAccounts(emptyBank), 0.01);
        assertEquals(0.0, report.getBankCreditSum(emptyBank), 0.01);
        assertTrue(report.getClientsSorted(emptyBank).isEmpty());
        assertTrue(report.getAccountsSortedBySum(emptyBank).isEmpty());
        assertTrue(report.getCustomerAccounts(emptyBank).isEmpty());
        assertTrue(report.getClientsByCity(emptyBank).isEmpty());
    }
}
