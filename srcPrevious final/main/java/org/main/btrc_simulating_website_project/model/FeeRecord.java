package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;

/** Fee collection record of a request (data owned by U12-1). */
public class FeeRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String requestId;    // {PF}/{FF}
    private final double amount;
    private boolean paid;
    private String receiptNo;

    public FeeRecord(String requestId, double amount, boolean paid, String receiptNo) {
        this.requestId = requestId;
        this.amount = amount;
        this.paid = paid;
        this.receiptNo = receiptNo;
    }

    public String getRequestId() { return requestId; }
    public double getAmount() { return amount; }
    public boolean isPaid() { return paid; }
    public String getReceiptNo() { return receiptNo; }
}
