package org.main.btrc_simulating_website_project.model;

import java.time.LocalDate;

/** Warning issued to an operator (U3-3 Warning Record Issuance). */
public class WarningRecord extends ComplianceRecord {
    private static final long serialVersionUID = 1L;

    public WarningRecord(String operatorId, LocalDate recordDate, String description) {
        super(operatorId, recordDate, description);
    }

    @Override
    public String getSource() { return "U3-3 Warning Record"; }
}
