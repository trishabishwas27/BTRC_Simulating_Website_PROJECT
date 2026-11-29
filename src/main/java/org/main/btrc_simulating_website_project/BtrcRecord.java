package org.main.btrc_simulating_website_project;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class BtrcRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String recordId;
    private String operator;
    private final LocalDate createdDate;

    public BtrcRecord(String recordId, String operator) {
        this.recordId = recordId;
        this.operator = operator;
        this.createdDate = LocalDate.now();
    }


    public BtrcRecord(String recordId) {
        this(recordId, BtrcConstants.NO_OPERATOR);
    }

    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public LocalDate getCreatedDate() { return createdDate; }


    public final String getRegulatoryBody() {
        return "Bangladesh Telecommunication Regulatory Commission (BTRC)";
    }


    public abstract String getRecordSummary();


    public String toString(boolean includeDate) {
        if (includeDate) {
            return getRecordSummary() + " | Created On: " + createdDate;
        }
        return toString();
    }

    @Override
    public String toString() {
        return getRecordSummary();
    }
}
