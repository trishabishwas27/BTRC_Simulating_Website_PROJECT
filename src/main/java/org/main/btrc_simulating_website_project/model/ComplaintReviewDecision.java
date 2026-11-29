package org.main.btrc_simulating_website_project.model;

public enum ComplaintReviewDecision {
    APPROVE_FINDINGS("Approve Findings and Close Case", ComplaintStatus.CLOSED, "None (case closed)"),
    REQUIRE_ACTION("Require Corrective Action", ComplaintStatus.ACTION_REQUIRED, "Enforcement Queue"),
    RETURN_FOR_INVESTIGATION("Return for Further Investigation", ComplaintStatus.UNDER_INVESTIGATION, "Investigation Queue"),
    ESCALATE("Escalate to Director", ComplaintStatus.ESCALATED_TO_DIRECTOR, "Director Queue");

    private final String label;
    private final ComplaintStatus resultingStatus;
    private final String nextQueue;

    ComplaintReviewDecision(String label, ComplaintStatus resultingStatus, String nextQueue) {
        this.label = label;
        this.resultingStatus = resultingStatus;
        this.nextQueue = nextQueue;
    }

    public String getLabel() { return label; }
    public ComplaintStatus getResultingStatus() { return resultingStatus; }
    public String getNextQueue() { return nextQueue; }

    @Override
    public String toString() { return label; }
}
