package org.main.btrc_simulating_website_project;

public class AnalyticsSummary {
    private String operator;
    private String category;
    private int totalComplaints;
    private String slaCompliance;
    private String faultPercentage;

    public AnalyticsSummary(String operator, String category, int totalComplaints, String slaCompliance, String faultPercentage) {
        this.operator = operator;
        this.category = category;
        this.totalComplaints = totalComplaints;
        this.slaCompliance = slaCompliance;
        this.faultPercentage = faultPercentage;
    }

    public String getOperator() { return operator; }
    public String getCategory() { return category; }
    public int getTotalComplaints() { return totalComplaints; }
    public String getSlaCompliance() { return slaCompliance; }
    public String getFaultPercentage() { return faultPercentage; }

}
