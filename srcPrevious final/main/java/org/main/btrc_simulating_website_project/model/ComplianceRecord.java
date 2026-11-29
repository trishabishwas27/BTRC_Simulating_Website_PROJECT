package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDate;

/** Super class of compliance information about an operator that the Licensing Officer reads. */
public abstract class ComplianceRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String operatorId;   // {FF}
    private final LocalDate recordDate;
    private final String description;

    protected ComplianceRecord(String operatorId, LocalDate recordDate, String description) {
        this.operatorId = operatorId;
        this.recordDate = recordDate;
        this.description = description;
    }

    public String getOperatorId() { return operatorId; }
    public LocalDate getRecordDate() { return recordDate; }
    public String getDescription() { return description; }

    /** Name of the BTRC record the information comes from. */
    public abstract String getSource();
}
