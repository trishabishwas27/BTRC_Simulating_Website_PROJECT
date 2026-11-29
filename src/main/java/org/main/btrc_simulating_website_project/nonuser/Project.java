package org.main.btrc_simulating_website_project.nonuser;

import java.time.LocalDate;

// A project of the division (status "Pending Review" = waiting for the Division Head)
public class Project extends Document {
    private String projectId, title, division, status, reviewDecision, reviewComments, requiredAction;
    private int progress;

    public Project(String projectId, String title, String division, int progress, int createdBy, LocalDate dateCreated) {
        super(dateCreated, createdBy);
        this.projectId = projectId;
        this.title = title;
        this.division = division;
        this.progress = progress;
        this.status = "Pending Review";
        this.reviewDecision = "";
        this.reviewComments = "";
        this.requiredAction = "";
    }

    public String getProjectId() {
        return projectId;
    }

    public String getTitle() {
        return title;
    }

    public String getDivision() {
        return division;
    }

    public int getProgress() {
        return progress;
    }

    // used by the table (shows 60%)
    public String getProgressText() {
        return progress + "%";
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
        return "Project";
    }

    @Override
    public String toString() {
        return "Project{" +
                "projectId='" + projectId + '\'' +
                ", title='" + title + '\'' +
                ", progress=" + progress +
                ", status='" + status + '\'' +
                '}';
    }
}
