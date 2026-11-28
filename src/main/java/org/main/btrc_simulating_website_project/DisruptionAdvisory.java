package org.main.btrc_simulating_website_project;

import java.io.Serializable;
import java.time.LocalDate;

public class DisruptionAdvisory implements Serializable {
    private String advisoryId;
    private String linkedOutageId;
    private String audience;
    private String operator;
    private String region;
    private String technology;
    private String title;
    private String affectedServices;
    private LocalDate expectedRestoration;
    private String message;
    private String status;
    private String publishedTime;

    public DisruptionAdvisory(String advisoryId, String linkedOutageId, String audience, String operator,
                              String region, String technology, String title, String affectedServices,
                              LocalDate expectedRestoration, String message, String status, String publishedTime) {
        this.advisoryId = advisoryId;
        this.linkedOutageId = linkedOutageId;
        this.audience = audience;
        this.operator = operator;
        this.region = region;
        this.technology = technology;
        this.title = title;
        this.affectedServices = affectedServices;
        this.expectedRestoration = expectedRestoration;
        this.message = message;
        this.status = status;
        this.publishedTime = publishedTime;
    }

    public String getAdvisoryId() { return advisoryId; }
    public String getLinkedOutageId() { return linkedOutageId; }
    public String getAudience() { return audience; }
    public String getOperator() { return operator; }
    public String getRegion() { return region; }
    public String getTechnology() { return technology; }
    public String getTitle() { return title; }
    public String getAffectedServices() { return affectedServices; }
    public LocalDate getExpectedRestoration() { return expectedRestoration; }
    public String getMessage() { return message; }
    public String getStatus() { return status; }
    public String getPublishedTime() { return publishedTime; }
}

