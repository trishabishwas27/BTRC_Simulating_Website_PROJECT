package org.main.btrc_simulating_website_project;


public final class Complaint extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String ticketId;
    private String citizenName;
    private String category;
    private String priority;
    private String status;

    public Complaint(String ticketId, String citizenName, String operator, String category) {
        super(ticketId, operator);
        this.ticketId = ticketId;
        this.citizenName = citizenName;
        this.category = category;
        this.priority = "Medium";
        this.status = "Open";
    }

    public Complaint(String ticketId, String citizenName, String operator, String category, String priority, String status) {
        super(ticketId, operator);
        this.ticketId = ticketId;
        this.citizenName = citizenName;
        this.category = category;
        this.priority = priority;
        this.status = status;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public void setCitizenName(String citizenName) {
        this.citizenName = citizenName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getRecordSummary() {
        return "Ticket: " + ticketId + " | Citizen: " + citizenName + " | Status: " + status;
    }
}
