package org.main.btrc_simulating_website_project;

import java.io.Serializable;
import java.time.LocalDate;

public class MediationRecord implements Serializable {
    private String ticketId;
    private String citizenName;
    private String operator;
    private String mediationOutcome;
    private String settlementType;
    private String compensationAmount;
    private LocalDate complianceDueDate;
    private String settlementTerms;

    public MediationRecord(String ticketId, String citizenName, String operator, String mediationOutcome,
                           String settlementType, String compensationAmount, LocalDate complianceDueDate,
                           String settlementTerms) {
        this.ticketId = ticketId;
        this.citizenName = citizenName;
        this.operator = operator;
        this.mediationOutcome = mediationOutcome;
        this.settlementType = settlementType;
        this.compensationAmount = compensationAmount;
        this.complianceDueDate = complianceDueDate;
        this.settlementTerms = settlementTerms;
    }

    public String getTicketId() { return ticketId; }
    public String getCitizenName() { return citizenName; }
    public String getOperator() { return operator; }
    public String getMediationOutcome() { return mediationOutcome; }
    public String getSettlementType() { return settlementType; }
    public String getCompensationAmount() { return compensationAmount; }
    public LocalDate getComplianceDueDate() { return complianceDueDate; }
    public String getSettlementTerms() { return settlementTerms; }
}