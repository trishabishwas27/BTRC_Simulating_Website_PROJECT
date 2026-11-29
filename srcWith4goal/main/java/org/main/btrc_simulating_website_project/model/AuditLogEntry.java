package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/** Audit trail entry written for every important action. */
public class AuditLogEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String actorId;
    private final String actorRole;
    private final String action;
    private final String referenceId;
    private final String details;
    private final LocalDateTime loggedAt;

    public AuditLogEntry(String actorId, String actorRole, String action, String referenceId, String details) {
        this.actorId = actorId;
        this.actorRole = actorRole;
        this.action = action;
        this.referenceId = referenceId;
        this.details = details;
        this.loggedAt = LocalDateTime.now();
    }

    public String getActorId() { return actorId; }
    public String getActorRole() { return actorRole; }
    public String getAction() { return action; }
    public String getReferenceId() { return referenceId; }
    public String getDetails() { return details; }
    public LocalDateTime getLoggedAt() { return loggedAt; }
}
