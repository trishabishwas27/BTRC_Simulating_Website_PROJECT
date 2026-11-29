package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/** An escalated citizen complaint (ticket) that needs Division Head review. */
public class ComplaintCase implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String ticketId;           // {PF}
    private final String citizenName;
    private final String category;
    private final String operatorId;         // {FF} -> Operator
    private ComplaintStatus status;
    private final String priority;
    private final LocalDate dateFiled;
    private final String description;
    private final ArrayList<String> attachments = new ArrayList<>();
    private String investigationFindings;
    private String evidence;
    private final ArrayList<String> communicationHistory = new ArrayList<>();
    private boolean requiresDivisionHeadReview;
    private String lockedBy;
    private int version;

    public ComplaintCase(String ticketId, String citizenName, String category, String operatorId,
                         ComplaintStatus status, String priority, LocalDate dateFiled, String description) {
        this.ticketId = ticketId;
        this.citizenName = citizenName;
        this.category = category;
        this.operatorId = operatorId;
        this.status = status;
        this.priority = priority;
        this.dateFiled = dateFiled;
        this.description = description;
        this.version = 1;
    }

    public boolean isLockedByAnother(String userId) { return lockedBy != null && !lockedBy.equals(userId); }
    public void touch() { this.version++; }

    public String getTicketId() { return ticketId; }
    public String getCitizenName() { return citizenName; }
    public String getCategory() { return category; }
    public String getOperatorId() { return operatorId; }
    public ComplaintStatus getStatus() { return status; }
    public String getPriority() { return priority; }
    public LocalDate getDateFiled() { return dateFiled; }
    public String getDescription() { return description; }
    public ArrayList<String> getAttachments() { return attachments; }
    public String getInvestigationFindings() { return investigationFindings; }
    public String getEvidence() { return evidence; }
    public ArrayList<String> getCommunicationHistory() { return communicationHistory; }
    public boolean isRequiresDivisionHeadReview() { return requiresDivisionHeadReview; }
    public String getLockedBy() { return lockedBy; }
    public int getVersion() { return version; }

    public void setStatus(ComplaintStatus status) { this.status = status; }
    public void setInvestigationFindings(String investigationFindings) { this.investigationFindings = investigationFindings; }
    public void setEvidence(String evidence) { this.evidence = evidence; }
    public void setRequiresDivisionHeadReview(boolean requiresDivisionHeadReview) { this.requiresDivisionHeadReview = requiresDivisionHeadReview; }
    public void setLockedBy(String lockedBy) { this.lockedBy = lockedBy; }
}
