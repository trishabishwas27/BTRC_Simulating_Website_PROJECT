package org.main.btrc_simulating_website_project.model;

public enum DecisionType {
    FORWARD("Forward for Approval"),
    REQUEST_INFO("Request Additional Information"),
    REJECT("Reject");

    private final String label;

    DecisionType(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
