package com.tss.accountapp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class NotificationProcessor {

    private final Map<String, NotificationService> notificationServices;
    private final NotificationService defaultNotifier;

    public void send(String type, String message, String recipient){

        NotificationService service =
                notificationServices.getOrDefault(type, defaultNotifier);

        service.sendNotification(message, recipient);
    }
}

