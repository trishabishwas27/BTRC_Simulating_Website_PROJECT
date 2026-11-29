package org.main.btrc_simulating_website_project.model;

/** Review of a division project by the Division Head. */
public class ProjectReviewRecord extends ReviewRecord {
    private static final long serialVersionUID = 1L;

    public ProjectReviewRecord(String reviewId, String projectId, String divisionHeadId,
                               String decision, String comments, String requiredAction) {
        super(reviewId, projectId, divisionHeadId, decision, comments, requiredAction);
    }

    public String getProjectId() { return getReferenceId(); }

    @Override
    public String getReviewSubject() { return "Project"; }
}
