package com.alexc.bankapp.email;

import com.alexc.bankapp.model.Client;

public class EmailNotificationListener {

    private final EmailService emailService;

    public EmailNotificationListener(EmailService emailService) {
        this.emailService = emailService;
    }

    public void onClientAdded(Client client) {
        Email email = new Email(
                client,
                "bank@luxoft.com",
                client.getName().toLowerCase().replace(" ", ".") + "@email.com",
                "Welcome to the Bank!",
                "Dear " + client.getName() + ", your account has been created."
        );
        emailService.sendNotificationEmail(email);
    }
}
