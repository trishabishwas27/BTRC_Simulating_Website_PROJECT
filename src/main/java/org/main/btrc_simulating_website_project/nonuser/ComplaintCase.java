package org.main.btrc_simulating_website_project.nonuser;

import java.time.LocalDate;

// A complaint that was escalated to the Division Head (status "Escalated" = waiting for review)
public class ComplaintCase extends Document {
    private String ticketId, citizenName, operator, category, priority, description;
    private String status, reviewDecision, reviewComments, requiredAction;

    public ComplaintCase(String ticketId, String citizenName, String operator, String category, String priority, String description, int createdBy, LocalDate dateFiled) {
        super(dateFiled, createdBy);
        this.ticketId = ticketId;
        this.citizenName = citizenName;
        this.operator = operator;
        this.category = category;
        this.priority = priority;
        this.description = description;
        this.status = "Escalated";
        this.reviewDecision = "";
        this.reviewComments = "";
        this.requiredAction = "";
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public String getOperator() {
        return operator;
    }

    public String getCategory() {
        return category;
    }

    public String getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReviewDecision() {
        return reviewDecision;
    }

    public void setReviewDecision(String reviewDecision) {
        this.reviewDecision = reviewDecision;
    }

    public String getReviewComments() {
        return reviewComments;
    }

    public void setReviewComments(String reviewComments) {
        this.reviewComments = reviewComments;
    }

    public String getRequiredAction() {
        return requiredAction;
    }

    public void setRequiredAction(String requiredAction) {
        this.requiredAction = requiredAction;
    }

    @Override
    public String getDocumentType() {
        return "Complaint Case";
    }

    @Override
    public String toString() {
        return "ComplaintCase{" +
                "ticketId='" + ticketId + '\'' +
                ", citizenName='" + citizenName + '\'' +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
