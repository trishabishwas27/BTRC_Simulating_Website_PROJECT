package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/** Super class of the review records written by the Division Head. */
public abstract class ReviewRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String reviewId;        // {PF}
    private final String referenceId;     // {FF} ticketId / projectId
    private final String divisionHeadId;  // {FF}
    private final String decision;
    private final String comments;
    private final String requiredAction;
    private final LocalDateTime reviewedAt;

    protected ReviewRecord(String reviewId, String referenceId, String divisionHeadId,
                           String decision, String comments, String requiredAction) {
        this.reviewId = reviewId;
        this.referenceId = referenceId;
        this.divisionHeadId = divisionHeadId;
        this.decision = decision;
        this.comments = comments;
        this.requiredAction = requiredAction;
        this.reviewedAt = LocalDateTime.now();
    }

    protected ReviewRecord(String reviewId, String referenceId, String divisionHeadId,
                           String decision, String comments, String requiredAction, LocalDateTime reviewedAt) {
        this.reviewId = reviewId;
        this.referenceId = referenceId;
        this.divisionHeadId = divisionHeadId;
        this.decision = decision;
        this.comments = comments;
        this.requiredAction = requiredAction;
        this.reviewedAt = reviewedAt;
    }

    public String getReviewId() { return reviewId; }
    public String getReferenceId() { return referenceId; }
    public String getDivisionHeadId() { return divisionHeadId; }
    public String getDecision() { return decision; }
    public String getComments() { return comments; }
    public String getRequiredAction() { return requiredAction; }
    public LocalDateTime getReviewedAt() { return reviewedAt; }

    /** Label of the thing that was reviewed (Complaint Case / Project). */
    public abstract String getReviewSubject();
}
