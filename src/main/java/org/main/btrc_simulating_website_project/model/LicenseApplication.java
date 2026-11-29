package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * A license request (New Application, Renewal, Transfer or Amendment) submitted by an operator.
 * The operator is referenced only by operatorId (foreign field {FF}) to keep the class normalized.
 */
public class LicenseApplication implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String requestId;          // {PF}
    private final String operatorId;         // {FF} -> Operator
    private final RequestType requestType;
    private String proposedCategory;
    private final LocalDate dateSubmitted;
    private ApplicationStatus status;

    private String assignedOfficerId;        // {FF} -> LicensingOfficer
    private String lockedBy;
    private int version;

    // Fields used by Renewal / Transfer / Amendment requests
    private String linkedLicenseNumber;      // {FF} -> LicenseRegistryRecord
    private LocalDate proposedExpiry;
    private String transfereeId;             // {FF} -> Operator
    private String amendmentField;
    private String currentValue;
    private String proposedValue;

    // Additional-information cycle
    private String requestedItems;
    private LocalDate infoDeadline;
    private LocalDateTime responseTimerStart;

    private String issuedLicenseNumber;

    public LicenseApplication(String requestId, String operatorId, RequestType requestType,
                              String proposedCategory, LocalDate dateSubmitted, ApplicationStatus status) {
        this.requestId = requestId;
        this.operatorId = operatorId;
        this.requestType = requestType;
        this.proposedCategory = proposedCategory;
        this.dateSubmitted = dateSubmitted;
        this.status = status;
        this.version = 1;
    }

    /** Number of days the request has been waiting; final requests are no longer pending. */
    public long getDaysPending() {
        if (status.isFinal()) {
            return 0;
        }
        return ChronoUnit.DAYS.between(dateSubmitted, LocalDate.now());
    }

    /** True when another officer holds the request. */
    public boolean isHeldByAnotherOfficer(String officerId) {
        boolean assignedElsewhere = assignedOfficerId != null && !assignedOfficerId.equals(officerId);
        boolean lockedElsewhere = lockedBy != null && !lockedBy.equals(officerId);
        return assignedElsewhere || lockedElsewhere;
    }

    public void touch() { this.version++; }

    public String getRequestId() { return requestId; }
    public String getOperatorId() { return operatorId; }
    public RequestType getRequestType() { return requestType; }
    public String getProposedCategory() { return proposedCategory; }
    public LocalDate getDateSubmitted() { return dateSubmitted; }
    public ApplicationStatus getStatus() { return status; }
    public String getAssignedOfficerId() { return assignedOfficerId; }
    public String getLockedBy() { return lockedBy; }
    public int getVersion() { return version; }
    public String getLinkedLicenseNumber() { return linkedLicenseNumber; }
    public LocalDate getProposedExpiry() { return proposedExpiry; }
    public String getTransfereeId() { return transfereeId; }
    public String getAmendmentField() { return amendmentField; }
    public String getCurrentValue() { return currentValue; }
    public String getProposedValue() { return proposedValue; }
    public String getRequestedItems() { return requestedItems; }
    public LocalDate getInfoDeadline() { return infoDeadline; }
    public LocalDateTime getResponseTimerStart() { return responseTimerStart; }
    public String getIssuedLicenseNumber() { return issuedLicenseNumber; }

    public void setProposedCategory(String proposedCategory) { this.proposedCategory = proposedCategory; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public void setAssignedOfficerId(String assignedOfficerId) { this.assignedOfficerId = assignedOfficerId; }
    public void setLockedBy(String lockedBy) { this.lockedBy = lockedBy; }
    public void setLinkedLicenseNumber(String linkedLicenseNumber) { this.linkedLicenseNumber = linkedLicenseNumber; }
    public void setProposedExpiry(LocalDate proposedExpiry) { this.proposedExpiry = proposedExpiry; }
    public void setTransfereeId(String transfereeId) { this.transfereeId = transfereeId; }
    public void setAmendmentField(String amendmentField) { this.amendmentField = amendmentField; }
    public void setCurrentValue(String currentValue) { this.currentValue = currentValue; }
    public void setProposedValue(String proposedValue) { this.proposedValue = proposedValue; }
    public void setRequestedItems(String requestedItems) { this.requestedItems = requestedItems; }
    public void setInfoDeadline(LocalDate infoDeadline) { this.infoDeadline = infoDeadline; }
    public void setResponseTimerStart(LocalDateTime responseTimerStart) { this.responseTimerStart = responseTimerStart; }
    public void setIssuedLicenseNumber(String issuedLicenseNumber) { this.issuedLicenseNumber = issuedLicenseNumber; }
}
