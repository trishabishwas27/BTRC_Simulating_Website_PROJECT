package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/** One status change of a request, complaint case or project. */
public class StatusHistoryEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String referenceId;    // {FF} requestId / ticketId / projectId
    private final String oldStatus;
    private final String newStatus;
    private final String changedBy;
    private final LocalDateTime changedAt;
    private final String note;

    public StatusHistoryEntry(String referenceId, String oldStatus, String newStatus,
                              String changedBy, String note) {
        this.referenceId = referenceId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedBy = changedBy;
        this.changedAt = LocalDateTime.now();
        this.note = note;
    }

    public StatusHistoryEntry(String referenceId, String oldStatus, String newStatus,
                              String changedBy, String note, LocalDateTime changedAt) {
        this.referenceId = referenceId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedBy = changedBy;
        this.changedAt = changedAt;
        this.note = note;
    }

    public String getReferenceId() { return referenceId; }
    public String getOldStatus() { return oldStatus; }
    public String getNewStatus() { return newStatus; }
    public String getChangedBy() { return changedBy; }
    public LocalDateTime getChangedAt() { return changedAt; }
    public String getNote() { return note; }
}
