package org.main.btrc_simulating_website_project.model;

import java.time.LocalDate;

/** Values the Licensing Officer enters while recording a decision (not stored; used to build a DecisionRecord). */
public class DecisionInput {
    private final DecisionType decisionType;
    private final String category;
    private final String reviewNotes;
    private final String reasonCode;
    private final String conditions;
    private final String requestedItems;
    private final LocalDate deadline;

    public DecisionInput(DecisionType decisionType, String category, String reviewNotes, String reasonCode,
                         String conditions, String requestedItems, LocalDate deadline) {
        this.decisionType = decisionType;
        this.category = category;
        this.reviewNotes = reviewNotes;
        this.reasonCode = reasonCode;
        this.conditions = conditions;
        this.requestedItems = requestedItems;
        this.deadline = deadline;
    }

    public DecisionType getDecisionType() { return decisionType; }
    public String getCategory() { return category; }
    public String getReviewNotes() { return reviewNotes; }
    public String getReasonCode() { return reasonCode; }
    public String getConditions() { return conditions; }
    public String getRequestedItems() { return requestedItems; }
    public LocalDate getDeadline() { return deadline; }
}
