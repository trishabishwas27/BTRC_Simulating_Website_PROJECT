package org.main.btrc_simulating_website_project;


public final class RepeatOffenderFlag extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private int offenseCount;
    private String thresholdStatus;
    private String enforcementAction;
    private String escalationJustification;

    public RepeatOffenderFlag(String operator, int offenseCount, String thresholdStatus,
                              String enforcementAction, String escalationJustification) {
        super(operator, operator);
        this.offenseCount = offenseCount;
        this.thresholdStatus = thresholdStatus;
        this.enforcementAction = enforcementAction;
        this.escalationJustification = escalationJustification;
    }
    public int getOffenseCount() { return offenseCount; }
    public String getThresholdStatus() { return thresholdStatus; }
    public String getEnforcementAction() { return enforcementAction; }
    public String getEscalationJustification() { return escalationJustification; }

    public void setThresholdStatus(String thresholdStatus) { this.thresholdStatus = thresholdStatus; }
    public void setEnforcementAction(String enforcementAction) { this.enforcementAction = enforcementAction; }
    public void setEscalationJustification(String escalationJustification) { this.escalationJustification = escalationJustification; }

    @Override
    public String getRecordSummary() {
        return "Repeat Offender | " + getOperator() + " | Offenses: " + offenseCount;
    }
}
