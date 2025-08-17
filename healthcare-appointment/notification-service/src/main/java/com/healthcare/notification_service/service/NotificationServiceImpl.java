package com.healthcare.notification_service.service;

import com.healthcare.notification_service.dto.NotificationDTO;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendNotification(NotificationDTO notificationDTO) {
        // For now just simulate notification
        if ("EMAIL".equalsIgnoreCase(notificationDTO.getType())) {
            System.out.println("📧 Sending EMAIL to " + notificationDTO.getRecipient() +
                    " | Subject: " + notificationDTO.getSubject() +
                    " | Message: " + notificationDTO.getMessage());
        } else if ("SMS".equalsIgnoreCase(notificationDTO.getType())) {
            System.out.println("📱 Sending SMS to " + notificationDTO.getRecipient() +
                    " | Message: " + notificationDTO.getMessage());
        } else {
            System.out.println("⚠ Unknown notification type: " + notificationDTO.getType());
        }
    }
}
