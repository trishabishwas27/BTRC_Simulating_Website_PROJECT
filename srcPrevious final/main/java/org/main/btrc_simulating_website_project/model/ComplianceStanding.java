package org.main.btrc_simulating_website_project.model;

/** Calculated (not stored) summary of an operator's compliance standing. */
public class ComplianceStanding {
    private final int warningCount;
    private final boolean repeatOffender;
    private final int openViolations;
    private final boolean feePaid;

    public ComplianceStanding(int warningCount, boolean repeatOffender, int openViolations, boolean feePaid) {
        this.warningCount = warningCount;
        this.repeatOffender = repeatOffender;
        this.openViolations = openViolations;
        this.feePaid = feePaid;
    }

    public int getWarningCount() { return warningCount; }
    public boolean isRepeatOffender() { return repeatOffender; }
    public int getOpenViolations() { return openViolations; }
    public boolean isFeePaid() { return feePaid; }

    public boolean isClean() {
        return warningCount == 0 && !repeatOffender && openViolations == 0 && feePaid;
    }

    public String describe() {
        return "Warnings (U3-3): " + warningCount
                + "\nRepeat-offender flag (U3-7): " + (repeatOffender ? "FLAGGED" : "Not flagged")
                + "\nOpen violations (U9-5): " + openViolations
                + "\nFee (U12-1): " + (feePaid ? "Paid" : "Not paid")
                + "\nOverall: " + (isClean() ? "Good standing" : "Compliance concerns exist");
    }
}
