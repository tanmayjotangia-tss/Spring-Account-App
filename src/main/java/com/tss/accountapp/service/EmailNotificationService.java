package com.tss.accountapp.service;

import com.tss.accountapp.entity.Account;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;


@Service("email")
@Primary
@Slf4j
public class EmailNotificationService implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {

        System.out.println("Sending EMAIL to " + recipient + " : " + message);

    }
}
