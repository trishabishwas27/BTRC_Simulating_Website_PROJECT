package org.main.btrc_simulating_website_project;

import java.time.LocalDate;

public final class PostIncidentReview extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private int outageId;
    private String area;
    private String reviewStatus;
    private String actionAdequacy;
    private LocalDate followUpDeadline;
    private String auditRemarks;

    public PostIncidentReview(int outageId, String operator, String area, String reviewStatus,
                              String actionAdequacy, LocalDate followUpDeadline, String auditRemarks) {
        super(String.valueOf(outageId), operator);
        this.outageId = outageId;
        this.area = area;
        this.reviewStatus = reviewStatus;
        this.actionAdequacy = actionAdequacy;
        this.followUpDeadline = followUpDeadline;
        this.auditRemarks = auditRemarks;
    }

    public int getOutageId() { return outageId; }
    public String getArea() { return area; }
    public String getReviewStatus() { return reviewStatus; }
    public String getActionAdequacy() { return actionAdequacy; }
    public LocalDate getFollowUpDeadline() { return followUpDeadline; }
    public String getAuditRemarks() { return auditRemarks; }

    @Override
    public String getRecordSummary() {
        return "Review | Outage: " + outageId + " | Status: " + reviewStatus;
    }
}
