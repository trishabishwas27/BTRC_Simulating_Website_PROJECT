package org.main.btrc_simulating_website_project;


public final class Investigation extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String ticketId;
    private String findings;
    private String evidence;
    private String determination;
    private String recommendedAction;
    private String attachments;
    private Complaint linkedComplaint;   // HAS-A (aggregation): the complaint being investigated

    public Investigation(String ticketId, String findings, String evidence,
                         String determination, String recommendedAction, String attachments) {
        super(ticketId);
        this.ticketId = ticketId;
        this.findings = findings;
        this.evidence = evidence;
        this.determination = determination;
        this.recommendedAction = recommendedAction;
        this.attachments = attachments;
    }

    public Complaint getLinkedComplaint() { return linkedComplaint; }
    public void setLinkedComplaint(Complaint linkedComplaint) { this.linkedComplaint = linkedComplaint; }

    public String getTicketId()

    { return ticketId; }

    public String getFindings()

    { return findings; }

    public String getEvidence()

    { return evidence; }

    public String getDetermination()

    { return determination; }

    public String getRecommendedAction()

    { return recommendedAction; }

    public String getAttachments()

    { return attachments; }

    public void setFindings(String findings) {
        this.findings = findings;
    }

    public void setEvidence(String evidence) {
        this.evidence = evidence;
    }

    public void setDetermination(String determination) {
        this.determination = determination;
    }

    public void setRecommendedAction(String recommendedAction) {
        this.recommendedAction = recommendedAction;
    }

    public void setAttachments(String attachments) {
        this.attachments = attachments;
    }

    @Override
    public String toString() {
        return "Investigation{" +
                "ticketId='" + ticketId + '\'' +
                ", findings='" + findings + '\'' +
                ", evidence='" + evidence + '\'' +
                ", determination='" + determination + '\'' +
                ", recommendedAction='" + recommendedAction + '\'' +
                ", attachments='" + attachments + '\'' +
                '}';
    }

    @Override
    public String getRecordSummary() {
        return "Investigation | Ticket: " + ticketId + " | Determination: " + determination;
    }
}
