package org.main.btrc_simulating_website_project;

import java.time.LocalDate;

public final class  Communication extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String ticketId;
    private String type;
    private String subject;
    private String message;
    private String attachments;
    private LocalDate date;
    private LocalDate deadline;
    private String status;

    public Communication(String ticketId, String operatorName, String type, String subject,
                         String message, String attachments, LocalDate date, LocalDate deadline, String status) {
        super(ticketId, operatorName);
        this.ticketId = ticketId;
        this.type = type;
        this.subject = subject;
        this.message = message;
        this.attachments = attachments;
        this.date = date;
        this.deadline = deadline;
        this.status = status;
    }

    public String getTicketId() { return ticketId; }
    public String getOperatorName() { return getOperator(); }
    public String getType() { return type; }
    public String getSubject() { return subject; }
    public String getMessage() { return message; }
    public String getAttachments() { return attachments; }
    public LocalDate getDate() { return date; }
    public LocalDate getDeadline() { return deadline; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String getRecordSummary() {
        return "Communication | Ticket: " + ticketId + " | Type: " + type + " | Status: " + status;
    }
}
