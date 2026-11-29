package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;
import java.time.LocalDate;

/** Licensing approval record (data owned by U11-1). Created as Pending when an officer forwards a request. */
public class ApprovalRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String requestId;    // {PF}/{FF}
    private ApprovalStatus status;
    private String approverName;
    private LocalDate decisionDate;

    public ApprovalRecord(String requestId, ApprovalStatus status, String approverName, LocalDate decisionDate) {
        this.requestId = requestId;
        this.status = status;
        this.approverName = approverName;
        this.decisionDate = decisionDate;
    }

    public String getRequestId() { return requestId; }
    public ApprovalStatus getStatus() { return status; }
    public String getApproverName() { return approverName; }
    public LocalDate getDecisionDate() { return decisionDate; }
    public boolean isApproved() { return status == ApprovalStatus.APPROVED; }
}
