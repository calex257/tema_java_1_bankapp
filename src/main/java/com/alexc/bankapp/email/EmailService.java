package com.alexc.bankapp.email;

public class EmailService {

    private final Queue queue;
    private final Thread senderThread;

    public EmailService() {
        this.queue = new Queue();
        this.senderThread = new Thread(() -> {
            while (true) {
                try {
                    Email email = queue.take();
                    if (email == null) {
                        break;
                    }
                    sendEmail(email);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("Email sender thread terminated.");
        }, "EmailSenderThread");
        senderThread.setDaemon(false);
        senderThread.start();
    }

    public void sendNotificationEmail(Email email) {
        queue.add(email);
    }

    private void sendEmail(Email email) {
        System.out.println("Sending email: " + email);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Email sent to " + email.getTo());
    }

    public void close() {
        queue.close();
        try {
            senderThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
