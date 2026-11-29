package org.main.btrc_simulating_website_project;

import java.time.LocalDate;

public final class WarningRecord extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String ticketId;
    private String violationCategory;
    private String regulationClause;
    private String warningSeverity;
    private LocalDate complianceDeadline;
    private String correctiveDirective;
    private String status;

    public WarningRecord(String ticketId, String operator, String violationCategory, String regulationClause,
                         String warningSeverity, LocalDate complianceDeadline, String correctiveDirective, String status) {
        super(ticketId, operator);
        this.ticketId = ticketId;
        this.violationCategory = violationCategory;
        this.regulationClause = regulationClause;
        this.warningSeverity = warningSeverity;
        this.complianceDeadline = complianceDeadline;
        this.correctiveDirective = correctiveDirective;
        this.status = status;
    }

    public String getTicketId() { return ticketId; }
    public String getViolationCategory() { return violationCategory; }
    public String getRegulationClause() { return regulationClause; }
    public String getWarningSeverity() { return warningSeverity; }
    public LocalDate getComplianceDeadline() { return complianceDeadline; }
    public String getCorrectiveDirective() { return correctiveDirective; }
    public String getStatus() { return status; }

    @Override
    public String getRecordSummary() {
        return "Warning | Ticket: " + ticketId + " | Severity: " + warningSeverity + " | Status: " + status;
    }
}
