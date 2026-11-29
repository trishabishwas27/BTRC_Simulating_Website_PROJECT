package org.main.btrc_simulating_website_project.model;

public enum ComplaintStatus {
    OPEN("Open"),
    UNDER_INVESTIGATION("Under Investigation"),
    ESCALATED("Escalated"),
    ACTION_REQUIRED("Action Required"),
    ESCALATED_TO_DIRECTOR("Escalated to Director"),
    CLOSED("Closed");

    private final String label;

    ComplaintStatus(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
