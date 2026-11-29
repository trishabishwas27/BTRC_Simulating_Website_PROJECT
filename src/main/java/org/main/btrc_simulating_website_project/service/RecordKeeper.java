package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.AuditLogEntry;
import org.main.btrc_simulating_website_project.model.BtrcUser;
import org.main.btrc_simulating_website_project.model.NotificationRecord;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;

import java.util.ArrayList;
import java.util.Comparator;

/** Writes the status history, audit trail and notifications that every goal has to produce. */
public class RecordKeeper {

    public void writeStatusHistory(String referenceId, String oldStatus, String newStatus,
                                   BtrcUser actor, String note) {
        Stores.HISTORY.add(new StatusHistoryEntry(referenceId, oldStatus, newStatus,
                actor.getFullName() + " (" + actor.getRoleName() + ")", note));
    }

    public void writeAudit(BtrcUser actor, String action, String referenceId, String details) {
        Stores.AUDIT.add(new AuditLogEntry(actor.getUserId(), actor.getRoleName(), action, referenceId, details));
    }

    public void sendNotification(String recipientId, String referenceId, String message) {
        Stores.NOTIFICATIONS.add(new NotificationRecord(recipientId, referenceId, message));
    }

    /** Status history of one request / case / project, oldest first. */
    public ArrayList<StatusHistoryEntry> getStatusHistory(String referenceId) {
        ArrayList<StatusHistoryEntry> result = new ArrayList<>();
        for (StatusHistoryEntry entry : Stores.HISTORY.readAll()) {
            if (entry.getReferenceId().equals(referenceId)) {
                result.add(entry);
            }
        }
        result.sort(Comparator.comparing(StatusHistoryEntry::getChangedAt));
        return result;
    }
}
