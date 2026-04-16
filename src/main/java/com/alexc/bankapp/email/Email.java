package com.alexc.bankapp.email;

import com.alexc.bankapp.model.Client;

public class Email {

    private Client client;
    private String from;
    private String to;
    private String subject;
    private String body;

    public Email(Client client, String from, String to, String subject, String body) {
        this.client = client;
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
    }

    public Client getClient() {
        return client;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }

    @Override
    public String toString() {
        return "Email [from=" + from + ", to=" + to + ", subject=" + subject + "]";
    }
}
