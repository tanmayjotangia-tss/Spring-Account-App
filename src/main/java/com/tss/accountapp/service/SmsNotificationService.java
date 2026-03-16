package com.tss.accountapp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service("sms")
@Slf4j
public class SmsNotificationService implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {

        System.out.println("Sending SMS to " + recipient + " : " + message);

    }
}
