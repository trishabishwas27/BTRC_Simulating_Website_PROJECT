package org.main.btrc_simulating_website_project.model;

public enum RequestType {
    NEW_APPLICATION("New Application"),
    RENEWAL("Renewal"),
    TRANSFER("Transfer"),
    AMENDMENT("Amendment");

    private final String label;

    RequestType(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
