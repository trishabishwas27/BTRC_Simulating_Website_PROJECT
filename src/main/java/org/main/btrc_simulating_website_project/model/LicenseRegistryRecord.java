package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Active/Expired license held by an operator (registry owned by U4-4).
 * Composition: the license owns its history list.
 */
public class LicenseRegistryRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String ACTIVE = "Active";
    public static final String EXPIRED = "Expired";
    public static final String SUSPENDED = "Suspended";
    public static final String REVOKED = "Revoked";

    private final String licenseNumber;    // {PF}
    private String operatorId;             // {FF}
    private String category;
    private final LocalDate issueDate;
    private LocalDate expiryDate;
    private String status;
    private String businessAddress;
    private String contactPhone;
    private final ArrayList<LicenseHistoryEntry> history = new ArrayList<>();

    public LicenseRegistryRecord(String licenseNumber, String operatorId, String category,
                                 LocalDate issueDate, LocalDate expiryDate, String status,
                                 String businessAddress, String contactPhone) {
        this.licenseNumber = licenseNumber;
        this.operatorId = operatorId;
        this.category = category;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.businessAddress = businessAddress;
        this.contactPhone = contactPhone;
    }

    public void addHistory(LicenseHistoryEntry entry) { history.add(entry); }

    public String getLicenseNumber() { return licenseNumber; }
    public String getOperatorId() { return operatorId; }
    public String getCategory() { return category; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public String getStatus() { return status; }
    public String getBusinessAddress() { return businessAddress; }
    public String getContactPhone() { return contactPhone; }
    public ArrayList<LicenseHistoryEntry> getHistory() { return history; }
    public boolean isActive() { return ACTIVE.equals(status); }

    public void setOperatorId(String operatorId) { this.operatorId = operatorId; }
    public void setCategory(String category) { this.category = category; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    public void setStatus(String status) { this.status = status; }
    public void setBusinessAddress(String businessAddress) { this.businessAddress = businessAddress; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
}
