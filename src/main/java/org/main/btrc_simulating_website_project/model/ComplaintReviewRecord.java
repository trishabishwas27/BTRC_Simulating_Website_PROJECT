package org.main.btrc_simulating_website_project.model;

/** Review of a complaint case by the Division Head (linked to Ticket ID and Division Head ID). */
public class ComplaintReviewRecord extends ReviewRecord {
    private static final long serialVersionUID = 1L;

    public ComplaintReviewRecord(String reviewId, String ticketId, String divisionHeadId,
                                 String decision, String comments, String requiredAction) {
        super(reviewId, ticketId, divisionHeadId, decision, comments, requiredAction);
    }

    public ComplaintReviewRecord(String reviewId, String ticketId, String divisionHeadId, String decision,
                                 String comments, String requiredAction, java.time.LocalDateTime reviewedAt) {
        super(reviewId, ticketId, divisionHeadId, decision, comments, requiredAction, reviewedAt);
    }

    public String getTicketId() { return getReferenceId(); }

    @Override
    public String getReviewSubject() { return "Complaint Case"; }
}
