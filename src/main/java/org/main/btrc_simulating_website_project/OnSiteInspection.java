package org.main.btrc_simulating_website_project;

import java.io.Serializable;
import java.time.LocalDate;

public class OnSiteInspection implements Serializable {
    private String inspectionId;
    private String siteId;
    private String location;
    private LocalDate inspectionDate;
    private String outcome;

    public OnSiteInspection(String inspectionId, String siteId, String location, LocalDate inspectionDate, String outcome) {
        this.inspectionId = inspectionId;
        this.siteId = siteId;
        this.location = location;
        this.inspectionDate = inspectionDate;
        this.outcome = outcome;
    }

    public String getInspectionId() {
        return inspectionId;
    }

    public void setInspectionId(String inspectionId) {
        this.inspectionId = inspectionId;
    }

    public String getSiteId() {
        return siteId;
    }

    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(LocalDate inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }
}
