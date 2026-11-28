package org.main.btrc_simulating_website_project;

import java.io.Serializable;

public class RepeatOffenderFlag implements Serializable {
    private String operator;
    private int offenseCount;
    private String thresholdStatus;
    private String enforcementAction;
    private String escalationJustification;

    public RepeatOffenderFlag(String operator, int offenseCount, String thresholdStatus,
                              String enforcementAction, String escalationJustification) {
        this.operator = operator;
        this.offenseCount = offenseCount;
        this.thresholdStatus = thresholdStatus;
        this.enforcementAction = enforcementAction;
        this.escalationJustification = escalationJustification;
    }

    public String getOperator() { return operator; }
    public int getOffenseCount() { return offenseCount; }
    public String getThresholdStatus() { return thresholdStatus; }
    public String getEnforcementAction() { return enforcementAction; }
    public String getEscalationJustification() { return escalationJustification; }

    public void setThresholdStatus(String thresholdStatus) { this.thresholdStatus = thresholdStatus; }
    public void setEnforcementAction(String enforcementAction) { this.enforcementAction = enforcementAction; }
    public void setEscalationJustification(String escalationJustification) { this.escalationJustification = escalationJustification; }
}