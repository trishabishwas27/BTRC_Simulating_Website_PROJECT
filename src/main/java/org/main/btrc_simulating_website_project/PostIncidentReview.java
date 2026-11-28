package org.main.btrc_simulating_website_project;

import java.io.Serializable;
import java.time.LocalDate;

public class PostIncidentReview implements Serializable {
    private int outageId;
    private String operator;
    private String area;
    private String reviewStatus;
    private String actionAdequacy;
    private LocalDate followUpDeadline;
    private String auditRemarks;

    public PostIncidentReview(int outageId, String operator, String area, String reviewStatus,
                              String actionAdequacy, LocalDate followUpDeadline, String auditRemarks) {
        this.outageId = outageId;
        this.operator = operator;
        this.area = area;
        this.reviewStatus = reviewStatus;
        this.actionAdequacy = actionAdequacy;
        this.followUpDeadline = followUpDeadline;
        this.auditRemarks = auditRemarks;
    }

    public int getOutageId() { return outageId; }
    public String getOperator() { return operator; }
    public String getArea() { return area; }
    public String getReviewStatus() { return reviewStatus; }
    public String getActionAdequacy() { return actionAdequacy; }
    public LocalDate getFollowUpDeadline() { return followUpDeadline; }
    public String getAuditRemarks() { return auditRemarks; }
}