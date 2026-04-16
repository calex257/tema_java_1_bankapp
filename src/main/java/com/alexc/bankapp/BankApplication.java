package com.alexc.bankapp;

import com.alexc.bankapp.email.Email;
import com.alexc.bankapp.email.EmailNotificationListener;
import com.alexc.bankapp.email.EmailService;
import com.alexc.bankapp.model.*;
import com.alexc.bankapp.exceptions.ClientExistsException;
import com.alexc.bankapp.report.BankReport;
import com.alexc.bankapp.report.BankReportStreams;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Bank bank = initializeBank();

        String mode = "normal";
        for (String arg : args) {
            if ("-statistics".equals(arg)) {
                mode = "statistics";
            } else if ("-demo".equals(arg)) {
                mode = "demo";
            }
        }

        switch (mode) {
            case "statistics":
                runStatisticsMode(bank);
                break;
            case "demo":
                runDemoMode(bank);
                break;
            default:
                runNormalMode(bank);
                break;
        }
    }

    private static Bank initializeBank() {
        Bank bank = new Bank("My Bank");

        Client alice = new Client("Alex", "Braila");
        alice.addAccount(new SavingAccount(10000));
        alice.addAccount(new CheckingAccount(5000, 200));

        Client bob = new Client("Rares", "Galati");
        bob.addAccount(new SavingAccount(2000));
        bob.addAccount(new CheckingAccount(-100, 500));

        Client charlie = new Client("Cristi", "Constanta");
        charlie.addAccount(new SavingAccount(3000));

        Client diana = new Client("Diana", "Iasi");
        diana.addAccount(new CheckingAccount(1500, 1000));
        diana.addAccount(new SavingAccount(500));

        try {
            bank.addClient(alice);
            bank.addClient(bob);
            bank.addClient(charlie);
            bank.addClient(diana);
        } catch (ClientExistsException e) {
            System.err.println(e.getMessage());
        }

        return bank;
    }

    private static void runNormalMode(Bank bank) {
        System.out.println("=== Bank Application ===");
        System.out.println("Bank: " + bank.getName());
        System.out.println("Clients: " + bank.getClients().size());

        EmailService emailService = new EmailService();
        EmailNotificationListener listener = new EmailNotificationListener(emailService);

        for (Client client : bank.getClients()) {
            listener.onClientAdded(client);
        }

        emailService.close();
        System.out.println("Application finished.");
    }

    private static void runStatisticsMode(Bank bank) {
        BankReport report = new BankReport();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bank Statistics Mode ===");
        System.out.println("Type 'display statistics' to show bank statistics, or 'exit' to quit.");

        while (scanner.hasNextLine()) {
            String command = scanner.nextLine().trim();
            if ("display statistics".equalsIgnoreCase(command)) {
                printStatistics(bank, report);
            } else if ("exit".equalsIgnoreCase(command)) {
                break;
            } else {
                System.out.println("Unknown command. Use 'display statistics' or 'exit'.");
            }
        }

        scanner.close();
    }

    private static void runDemoMode(Bank bank) {
        BankReport report = new BankReport();
        BankReportStreams streamReport = new BankReportStreams();
        EmailService emailService = new EmailService();
        EmailNotificationListener listener = new EmailNotificationListener(emailService);
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bank Application Demo ===");
        System.out.println("[main] Sending welcome emails asynchronously...\n");

        for (Client client : bank.getClients()) {
            listener.onClientAdded(client);
        }

        String[] notifications = {
            "Your account statement is ready",
            "New interest rate applied to your savings",
            "Security alert: please verify your recent login",
            "Monthly fee has been charged",
            "Overdraft protection activated",
            "New promotion: 0% transfer fee this month"
        };
        int i = 0;
        for (Client client : bank.getClients()) {
            for (int j = 0; j < 3; j++) {
                String subject = notifications[(i + j) % notifications.length];
                String to = client.getName().toLowerCase().replace(" ", ".") + "@email.com";
                emailService.sendNotificationEmail(
                        new Email(client, "bank@luxoft.com", to, subject,
                                "Dear " + client.getName() + ", " + subject.toLowerCase() + "."));
            }
            i++;
        }

        System.out.println("\n[main] Emails are being sent in the background.");
        System.out.println("Commands: 'display statistics', 'display streams', 'exit'");

        while (scanner.hasNextLine()) {
            String command = scanner.nextLine().trim();
            if ("display statistics".equalsIgnoreCase(command)) {
                System.out.println("\n--- Statistics (collections) ---");
                printStatistics(bank, report);
            } else if ("display streams".equalsIgnoreCase(command)) {
                System.out.println("\n--- Statistics (streams) ---");
                printStreamStatistics(bank, streamReport);
            } else if ("exit".equalsIgnoreCase(command)) {
                break;
            } else {
                System.out.println("Unknown command. Use 'display statistics', 'display streams', or 'exit'.");
            }
        }

        scanner.close();
        System.out.println("[main] Shutting down email service (waiting for pending emails)...");
        emailService.close();
        System.out.println("[main] Done.");
    }

    private static void printStreamStatistics(Bank bank, BankReportStreams report) {
        System.out.println("  Number of clients: " + report.getNumberOfClients(bank));
        System.out.println("  Number of accounts: " + report.getNumberOfAccounts(bank));
        System.out.println("  Total sum in accounts: " + report.getTotalSumInAccounts(bank));
        System.out.println("  Bank credit sum: " + report.getBankCreditSum(bank));

        System.out.println("  Clients sorted:");
        report.getClientsSorted(bank).forEach(c -> System.out.println("    " + c.getName()));

        System.out.println("  Accounts sorted by balance:");
        report.getAccountsSortedBySum(bank).forEach(a -> System.out.println("    " + a));

        System.out.println("  Customer accounts:");
        Map<Client, Collection<Account>> customerAccounts = report.getCustomerAccounts(bank);
        customerAccounts.forEach((client, accounts) -> {
            System.out.println("    " + client.getName() + ":");
            accounts.forEach(a -> System.out.println("      " + a));
        });

        System.out.println("  Clients by city:");
        Map<String, List<Client>> clientsByCity = report.getClientsByCity(bank);
        clientsByCity.forEach((city, clients) -> {
            System.out.println("    " + city + ":");
            clients.forEach(c -> System.out.println("      " + c.getName()));
        });
    }

    private static void printStatistics(Bank bank, BankReport report) {
        System.out.println("  Number of clients: " + report.getNumberOfClients(bank));
        System.out.println("  Number of accounts: " + report.getNumberOfAccounts(bank));
        System.out.println("  Total sum in accounts: " + report.getTotalSumInAccounts(bank));
        System.out.println("  Bank credit sum: " + report.getBankCreditSum(bank));

        System.out.println("  Clients sorted:");
        report.getClientsSorted(bank).forEach(c -> System.out.println("    " + c.getName()));

        System.out.println("  Accounts sorted by balance:");
        report.getAccountsSortedBySum(bank).forEach(a -> System.out.println("    " + a));

        System.out.println("  Customer accounts:");
        Map<Client, Collection<Account>> customerAccounts = report.getCustomerAccounts(bank);
        customerAccounts.forEach((client, accounts) -> {
            System.out.println("    " + client.getName() + ":");
            accounts.forEach(a -> System.out.println("      " + a));
        });

        System.out.println("  Clients by city:");
        Map<String, List<Client>> clientsByCity = report.getClientsByCity(bank);
        clientsByCity.forEach((city, clients) -> {
            System.out.println("    " + city + ":");
            clients.forEach(c -> System.out.println("      " + c.getName()));
        });
    }
}
