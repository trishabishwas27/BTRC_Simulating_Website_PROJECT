package org.main.btrc_simulating_website_project;

public final class ServiceDisruption extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private final int outageId;          // BUG FIX: was "private int getoutageId;" (typo -> compile error)
    private String region;
    private String severity;
    private String status;

    public ServiceDisruption(int outageId, String region, String operator, String severity, String status) {
        super(String.valueOf(outageId), operator);
        this.outageId = outageId;
        this.region = region;
        this.severity = severity;
        this.status = status;
    }

    public int getOutageId() { return outageId; }
    public String getRegion() { return region; }
    public String getSeverity() { return severity; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
    public void setSeverity(String severity) { this.severity = severity; }
    public void setRegion(String region) { this.region = region; }

    @Override
    public String getRecordSummary() {
        return "Outage #" + outageId + " | Operator: " + getOperator() + " | Region: " + region + " | Status: " + status;
    }

    @Override
    public String toString() {
        return "ServiceDisruption{" +
                "outageId=" + outageId +
                ", region='" + region + '\'' +
                ", operator='" + getOperator() + '\'' +
                ", severity='" + severity + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
