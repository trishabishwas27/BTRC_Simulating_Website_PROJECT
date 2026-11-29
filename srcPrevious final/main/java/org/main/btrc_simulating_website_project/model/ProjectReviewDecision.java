package org.main.btrc_simulating_website_project.model;

public enum ProjectReviewDecision {
    APPROVE("Approve Project Progress", ProjectStatus.APPROVED),
    REQUEST_REVISION("Request Revision", ProjectStatus.REVISION_REQUESTED),
    PUT_ON_HOLD("Put Project On Hold", ProjectStatus.ON_HOLD),
    REJECT("Reject Project", ProjectStatus.REJECTED);

    private final String label;
    private final ProjectStatus resultingStatus;

    ProjectReviewDecision(String label, ProjectStatus resultingStatus) {
        this.label = label;
        this.resultingStatus = resultingStatus;
    }

    public String getLabel() { return label; }
    public ProjectStatus getResultingStatus() { return resultingStatus; }

    @Override
    public String toString() { return label; }
}
