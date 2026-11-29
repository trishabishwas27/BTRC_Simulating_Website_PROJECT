package org.main.btrc_simulating_website_project.model;

public enum ProjectStatus {
    IN_PROGRESS("In Progress"),
    PENDING_REVIEW("Pending Division Review"),
    APPROVED("Approved"),
    REVISION_REQUESTED("Revision Requested"),
    ON_HOLD("On Hold"),
    REJECTED("Rejected");

    private final String label;

    ProjectStatus(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
