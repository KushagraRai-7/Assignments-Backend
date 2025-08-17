package com.learning.notification_service.service;

import com.learning.notification_service.dto.NotificationRequest;
import com.learning.notification_service.dto.NotificationResponse;

import java.util.List;

public interface NotificationService {
    NotificationResponse createNotification(NotificationRequest request);
    List<NotificationResponse> getUserNotifications(Long userId);
    void markAsRead(Long notificationId);
}
