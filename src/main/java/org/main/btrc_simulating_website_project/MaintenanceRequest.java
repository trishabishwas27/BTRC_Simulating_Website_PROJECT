package org.main.btrc_simulating_website_project;

import java.time.LocalDate;

public final class MaintenanceRequest extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String requestId;
    private String targetArea;
    private String affectedTechnology;
    private String proposedWindow;
    private String estimatedImpact;
    private String status;
    private LocalDate revisedStart;
    private LocalDate revisedEnd;
    private String officerInstructions;

    public MaintenanceRequest(String requestId, String operator, String targetArea, String affectedTechnology,
                              String proposedWindow, String estimatedImpact, String status) {
        super(requestId, operator);
        this.requestId = requestId;
        this.targetArea = targetArea;
        this.affectedTechnology = affectedTechnology;
        this.proposedWindow = proposedWindow;
        this.estimatedImpact = estimatedImpact;
        this.status = status;
    }

    public String getRequestId() { return requestId; }
    public String getTargetArea() { return targetArea; }
    public String getAffectedTechnology() { return affectedTechnology; }
    public String getProposedWindow() { return proposedWindow; }
    public String getEstimatedImpact() { return estimatedImpact; }
    public String getStatus() { return status; }
    public LocalDate getRevisedStart() { return revisedStart; }
    public LocalDate getRevisedEnd() { return revisedEnd; }
    public String getOfficerInstructions() { return officerInstructions; }

    public void setStatus(String status) { this.status = status; }
    public void setRevisedStart(LocalDate revisedStart) { this.revisedStart = revisedStart; }
    public void setRevisedEnd(LocalDate revisedEnd) { this.revisedEnd = revisedEnd; }
    public void setOfficerInstructions(String officerInstructions) { this.officerInstructions = officerInstructions; }

    @Override
    public String getRecordSummary() {
        return "Maintenance | Request: " + requestId + " | Status: " + status;
    }
}
