package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;

/** Applicant background record (data owned by U4-10). */
public class BackgroundRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String subjectId;    // {PF} operatorId of the checked party
    private boolean complete;
    private String summary;

    public BackgroundRecord(String subjectId, boolean complete, String summary) {
        this.subjectId = subjectId;
        this.complete = complete;
        this.summary = summary;
    }

    public String getSubjectId() { return subjectId; }
    public boolean isComplete() { return complete; }
    public String getSummary() { return summary; }
}
