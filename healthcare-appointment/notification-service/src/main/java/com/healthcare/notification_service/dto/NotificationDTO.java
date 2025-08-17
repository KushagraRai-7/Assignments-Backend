package com.healthcare.notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationDTO {
    private String recipient;   // email or phone number
    private String subject;     // for email (can ignore for SMS)
    private String message;     // notification body
    private String type;        // "EMAIL" or "SMS"
}
