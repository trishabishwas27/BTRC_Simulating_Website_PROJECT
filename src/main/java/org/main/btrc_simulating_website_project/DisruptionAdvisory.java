package org.main.btrc_simulating_website_project;

import java.time.LocalDate;

public final class DisruptionAdvisory extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String advisoryId;
    private String linkedOutageId;
    private String audience;
    private String region;
    private String technology;
    private String title;
    private String affectedServices;
    private LocalDate expectedRestoration;
    private String message;
    private String status;
    private String publishedTime;
    private ServiceDisruption linkedDisruption;   // HAS-A (aggregation): the outage this advisory is about

    public DisruptionAdvisory(String advisoryId, String linkedOutageId, String audience, String operator,
                              String region, String technology, String title, String affectedServices,
                              LocalDate expectedRestoration, String message, String status, String publishedTime) {
        super(advisoryId, operator);
        this.advisoryId = advisoryId;
        this.linkedOutageId = linkedOutageId;
        this.audience = audience;
        this.region = region;
        this.technology = technology;
        this.title = title;
        this.affectedServices = affectedServices;
        this.expectedRestoration = expectedRestoration;
        this.message = message;
        this.status = status;
        this.publishedTime = publishedTime;
    }

    public ServiceDisruption getLinkedDisruption() { return linkedDisruption; }
    public void setLinkedDisruption(ServiceDisruption linkedDisruption) { this.linkedDisruption = linkedDisruption; }

    public String getAdvisoryId() { return advisoryId; }
    public String getLinkedOutageId() { return linkedOutageId; }
    public String getAudience() { return audience; }
    public String getRegion() { return region; }
    public String getTechnology() { return technology; }
    public String getTitle() { return title; }
    public String getAffectedServices() { return affectedServices; }
    public LocalDate getExpectedRestoration() { return expectedRestoration; }
    public String getMessage() { return message; }
    public String getStatus() { return status; }
    public String getPublishedTime() { return publishedTime; }

    @Override
    public String getRecordSummary() {
        return "Advisory | " + advisoryId + " | Outage: " + linkedOutageId + " | Status: " + status;
    }
}
