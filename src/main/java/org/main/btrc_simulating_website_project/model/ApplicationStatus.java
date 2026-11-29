package org.main.btrc_simulating_website_project.model;

public enum ApplicationStatus {
    SUBMITTED("Submitted"),
    INFO_PROVIDED("Info Provided"),
    UNDER_REVIEW("Under Review"),
    INFO_REQUESTED("Info Requested"),
    PENDING_APPROVAL("Pending Approval"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
    ISSUED("Issued"),
    COMPLETED("Completed");

    private final String label;

    ApplicationStatus(String label) { this.label = label; }

    public String getLabel() { return label; }

    /** A request in a final state no longer needs the officer. */
    public boolean isFinal() {
        return this == REJECTED || this == ISSUED || this == COMPLETED;
    }

    @Override
    public String toString() { return label; }
}
