package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/** The Licensing Officer's recommendation recorded against a request. */
public class DecisionRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String decisionId;     // {PF}
    private final String requestId;      // {FF}
    private final String officerId;      // {FF}
    private final DecisionType decisionType;
    private final String category;
    private final String reviewNotes;
    private final String reasonCode;
    private final String conditions;
    private final String requestedItems;
    private final String deadline;
    private final LocalDateTime decidedAt;

    public DecisionRecord(String decisionId, String requestId, String officerId, DecisionInput input) {
        this.decisionId = decisionId;
        this.requestId = requestId;
        this.officerId = officerId;
        this.decisionType = input.getDecisionType();
        this.category = input.getCategory();
        this.reviewNotes = input.getReviewNotes();
        this.reasonCode = input.getReasonCode();
        this.conditions = input.getConditions();
        this.requestedItems = input.getRequestedItems();
        this.deadline = input.getDeadline() == null ? "" : input.getDeadline().toString();
        this.decidedAt = LocalDateTime.now();
    }

    public String getDecisionId() { return decisionId; }
    public String getRequestId() { return requestId; }
    public String getOfficerId() { return officerId; }
    public DecisionType getDecisionType() { return decisionType; }
    public String getCategory() { return category; }
    public String getReviewNotes() { return reviewNotes; }
    public String getReasonCode() { return reasonCode; }
    public String getConditions() { return conditions; }
    public String getRequestedItems() { return requestedItems; }
    public String getDeadline() { return deadline; }
    public LocalDateTime getDecidedAt() { return decidedAt; }
}
