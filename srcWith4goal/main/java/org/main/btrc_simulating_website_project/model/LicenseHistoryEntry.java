package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDate;

/** Keeps the old information of a license when an approved change is applied. */
public class LicenseHistoryEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    private final LocalDate changeDate;
    private final String requestId;
    private final String changeType;
    private final String fieldName;
    private final String oldValue;
    private final String newValue;

    public LicenseHistoryEntry(LocalDate changeDate, String requestId, String changeType,
                               String fieldName, String oldValue, String newValue) {
        this.changeDate = changeDate;
        this.requestId = requestId;
        this.changeType = changeType;
        this.fieldName = fieldName;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    public LocalDate getChangeDate() { return changeDate; }
    public String getRequestId() { return requestId; }
    public String getChangeType() { return changeType; }
    public String getFieldName() { return fieldName; }
    public String getOldValue() { return oldValue; }
    public String getNewValue() { return newValue; }
}
