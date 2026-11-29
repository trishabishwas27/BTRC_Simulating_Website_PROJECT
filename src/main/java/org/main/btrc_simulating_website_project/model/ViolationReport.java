package org.main.btrc_simulating_website_project.model;

import java.time.LocalDate;

/** Violation reported against an operator (U9-5 Violation Reporting). */
public class ViolationReport extends ComplianceRecord {
    private static final long serialVersionUID = 1L;

    private boolean resolved;

    public ViolationReport(String operatorId, LocalDate recordDate, String description, boolean resolved) {
        super(operatorId, recordDate, description);
        this.resolved = resolved;
    }

    public boolean isResolved() { return resolved; }

    @Override
    public String getSource() { return "U9-5 Violation Report"; }
}
