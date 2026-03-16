package com.tss.accountapp.service;

import com.tss.accountapp.entity.Account;

public interface NotificationService {

    void sendNotification(String message, String recipient);

}
