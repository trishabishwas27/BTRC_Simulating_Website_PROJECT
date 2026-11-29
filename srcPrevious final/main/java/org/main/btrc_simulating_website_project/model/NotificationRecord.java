package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/** Notification sent to an operator, citizen or internal queue. */
public class NotificationRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String recipientId;
    private final String referenceId;
    private final String message;
    private final LocalDateTime sentAt;

    public NotificationRecord(String recipientId, String referenceId, String message) {
        this.recipientId = recipientId;
        this.referenceId = referenceId;
        this.message = message;
        this.sentAt = LocalDateTime.now();
    }

    public String getRecipientId() { return recipientId; }
    public String getReferenceId() { return referenceId; }
    public String getMessage() { return message; }
    public LocalDateTime getSentAt() { return sentAt; }
}
