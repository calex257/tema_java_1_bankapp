package com.alexc.bankapp.email;

import java.util.ArrayList;
import java.util.List;

public class Queue {

    private final List<Email> queue = new ArrayList<>();
    private boolean closed = false;

    public synchronized void add(Email email) {
        if (closed) {
            throw new IllegalStateException("Queue is closed, cannot add new emails");
        }
        queue.add(email);
        notifyAll();
    }

    public synchronized Email take() throws InterruptedException {
        while (queue.isEmpty() && !closed) {
            wait();
        }
        if (queue.isEmpty()) {
            return null;
        }
        return queue.remove(0);
    }

    public synchronized boolean isEmpty() {
        return queue.isEmpty();
    }

    public synchronized boolean isClosed() {
        return closed;
    }

    public synchronized void close() {
        closed = true;
        notifyAll();
    }
}
