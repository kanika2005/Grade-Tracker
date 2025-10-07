package com.example.gradetracker.service;

import org.springframework.stereotype.Service;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.List;
import java.util.ArrayList;

@Service
public class NotificationService {
    private final Deque<String> notifications = new ConcurrentLinkedDeque<>();

    public void add(String msg) {
        notifications.addFirst(msg);
        // keep last 20
        while (notifications.size() > 20) {
            notifications.removeLast();
        }
    }

    public List<String> getRecent() {
        return new ArrayList<>(notifications);
    }
}