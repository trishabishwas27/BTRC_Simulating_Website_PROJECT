package org.main.btrc_simulating_website_project.nonuser;

import java.time.LocalDate;

// A request of an operator: "New Application", "Renewal", "Transfer" or "Amendment"
// Status flow: Submitted -> Pending Approval / Info Requested / Rejected -> Approved -> Issued (new) or Completed (change)
public class LicenseRequest extends Document {
    private String requestId, operatorName, requestType, category, linkedLicense, details;
    private String status, decision, reviewNotes, licenseNumber;

    public LicenseRequest(String requestId, String operatorName, String requestType, String category, String linkedLicense, String details, int createdBy, LocalDate dateSubmitted) {
        super(dateSubmitted, createdBy);
        this.requestId = requestId;
        this.operatorName = operatorName;
        this.requestType = requestType;
        this.category = category;
        this.linkedLicense = linkedLicense;
        this.details = details;
        this.status = "Submitted";
        this.decision = "";
        this.reviewNotes = "";
        this.licenseNumber = "";
    }

    public String getRequestId() {
        return requestId;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public String getRequestType() {
        return requestType;
    }

    public String getCategory() {
        return category;
    }

    public String getLinkedLicense() {
        return linkedLicense;
    }

    public String getDetails() {
        return details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public String getReviewNotes() {
        return reviewNotes;
    }

    public void setReviewNotes(String reviewNotes) {
        this.reviewNotes = reviewNotes;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    @Override
    public String getDocumentType() {
        return "License Request";
    }

    @Override
    public String toString() {
        return "LicenseRequest{" +
                "requestId='" + requestId + '\'' +
                ", operatorName='" + operatorName + '\'' +
                ", requestType='" + requestType + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
