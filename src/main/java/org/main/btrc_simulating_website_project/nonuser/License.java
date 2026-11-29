package org.main.btrc_simulating_website_project.nonuser;

import java.time.LocalDate;

// A license in the license registry
public class License extends Document {
    private String licenseNumber, operatorName, category, status, history;
    private LocalDate expiryDate;

    public License(String licenseNumber, String operatorName, String category, LocalDate issueDate, LocalDate expiryDate, int issuedBy) {
        super(issueDate, issuedBy);       // issueDate and issuedBy are kept in Document
        this.licenseNumber = licenseNumber;
        this.operatorName = operatorName;
        this.category = category;
        this.expiryDate = expiryDate;
        this.status = "Active";
        this.history = "";
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getExpiryText() {
        return expiryDate.toString();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHistory() {
        return history;
    }

    // the old information is kept here when an approved change is applied
    public void addHistory(String line) {
        if (history.isEmpty()) {
            history = line;
        }
        else {
            history = history + " | " + line;
        }
    }

    @Override
    public String getDocumentType() {
        return "License";
    }

    @Override
    public String toString() {
        return "License{" +
                "licenseNumber='" + licenseNumber + '\'' +
                ", operatorName='" + operatorName + '\'' +
                ", category='" + category + '\'' +
                ", expiryDate=" + expiryDate +
                ", status='" + status + '\'' +
                '}';
    }
}
