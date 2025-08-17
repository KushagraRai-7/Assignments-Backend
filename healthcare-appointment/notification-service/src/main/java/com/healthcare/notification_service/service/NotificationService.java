package com.healthcare.notification_service.service;

import com.healthcare.notification_service.dto.NotificationDTO;

public interface NotificationService {
    void sendNotification(NotificationDTO notificationDTO);
}
