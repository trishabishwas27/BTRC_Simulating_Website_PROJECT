package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/** A project assigned to a BTRC division. */
public class Project implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String projectId;          // {PF}
    private final String title;
    private final String divisionName;
    private ProjectStatus status;
    private final int progressPercent;
    private final LocalDate startDate;
    private LocalDate endDate;
    private final String description;
    private final ArrayList<String> documents = new ArrayList<>();
    private boolean requiresDivisionHeadReview;
    private boolean extensionRequested;
    private LocalDate requestedEndDate;
    private String extensionReason;
    private int version;

    public Project(String projectId, String title, String divisionName, ProjectStatus status,
                   int progressPercent, LocalDate startDate, LocalDate endDate, String description) {
        this.projectId = projectId;
        this.title = title;
        this.divisionName = divisionName;
        this.status = status;
        this.progressPercent = progressPercent;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
        this.version = 1;
    }

    public void touch() { this.version++; }

    public String getProjectId() { return projectId; }
    public String getTitle() { return title; }
    public String getDivisionName() { return divisionName; }
    public ProjectStatus getStatus() { return status; }
    public int getProgressPercent() { return progressPercent; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getDescription() { return description; }
    public ArrayList<String> getDocuments() { return documents; }
    public boolean isRequiresDivisionHeadReview() { return requiresDivisionHeadReview; }
    public int getVersion() { return version; }

    public boolean isExtensionRequested() { return extensionRequested; }
    public LocalDate getRequestedEndDate() { return requestedEndDate; }
    public String getExtensionReason() { return extensionReason; }

    public void requestExtension(LocalDate newEndDate, String reason) {
        this.extensionRequested = true;
        this.requestedEndDate = newEndDate;
        this.extensionReason = reason;
    }

    public void clearExtensionRequest() { this.extensionRequested = false; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setStatus(ProjectStatus status) { this.status = status; }
    public void setRequiresDivisionHeadReview(boolean requiresDivisionHeadReview) { this.requiresDivisionHeadReview = requiresDivisionHeadReview; }
}
