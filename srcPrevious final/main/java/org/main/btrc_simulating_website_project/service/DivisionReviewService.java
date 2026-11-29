package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.ComplaintCase;
import org.main.btrc_simulating_website_project.model.ComplaintReviewDecision;
import org.main.btrc_simulating_website_project.model.ComplaintReviewRecord;
import org.main.btrc_simulating_website_project.model.ComplaintStatus;
import org.main.btrc_simulating_website_project.model.DivisionHead;
import org.main.btrc_simulating_website_project.model.Project;
import org.main.btrc_simulating_website_project.model.ProjectReviewDecision;
import org.main.btrc_simulating_website_project.model.ProjectReviewRecord;
import org.main.btrc_simulating_website_project.model.ProjectStatus;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Business logic of User-8 (Division Head):
 * Goal-1 Complaint Case Review, Goal-2 Project Review.
 */
public class DivisionReviewService {

    public static final int MIN_COMMENT_LENGTH = 20;

    public static final String FIELD_DECISION = "decision";
    public static final String FIELD_COMMENTS = "comments";
    public static final String FIELD_ACTION = "action";

    private final DivisionHead head;
    private final RecordKeeper recordKeeper = new RecordKeeper();

    public DivisionReviewService(DivisionHead head) {
        this.head = head;
    }

    public DivisionHead getHead() { return head; }

    // ===================================================== Goal-1: complaint case

    /** Complaint review queue; optionally also the cases that no longer need review. */
    public ArrayList<ComplaintCase> searchComplaints(String keyword, boolean includeAll) {
        String key = keyword == null ? "" : keyword.trim().toLowerCase();
        ArrayList<ComplaintCase> result = new ArrayList<>();
        for (ComplaintCase c : Stores.COMPLAINTS.readAll()) {
            if (!includeAll && !c.isRequiresDivisionHeadReview()) {
                continue;
            }
            if (!key.isEmpty()) {
                String text = (c.getTicketId() + " " + c.getCitizenName() + " " + c.getCategory() + " "
                        + Stores.operatorName(c.getOperatorId()) + " " + c.getStatus() + " " + c.getPriority())
                        .toLowerCase();
                if (!text.contains(key)) {
                    continue;
                }
            }
            result.add(c);
        }
        result.sort(Comparator.comparing(ComplaintCase::getDateFiled));
        return result;
    }

    public ComplaintCase findComplaint(String ticketId) {
        for (ComplaintCase c : Stores.COMPLAINTS.readAll()) {
            if (c.getTicketId().equals(ticketId)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<ComplaintReviewRecord> getComplaintReviews(String ticketId) {
        ArrayList<ComplaintReviewRecord> result = new ArrayList<>();
        for (ComplaintReviewRecord r : Stores.COMPLAINT_REVIEWS.readAll()) {
            if (r.getTicketId().equals(ticketId)) {
                result.add(r);
            }
        }
        return result;
    }

    public ArrayList<StatusHistoryEntry> getHistory(String referenceId) {
        return recordKeeper.getStatusHistory(referenceId);
    }

    /** Event-5: the case must need Division Head review, must not be Closed and must not be locked by someone else. */
    public OperationResult beginComplaintReview(String ticketId) {
        try {
            ArrayList<ComplaintCase> all = Stores.COMPLAINTS.readAll();
            ComplaintCase c = null;
            for (ComplaintCase candidate : all) {
                if (candidate.getTicketId().equals(ticketId)) {
                    c = candidate;
                }
            }
            if (c == null) {
                return OperationResult.fail("Case " + ticketId + " was not found.");
            }
            if (c.getStatus() == ComplaintStatus.CLOSED) {
                return OperationResult.fail("The case is Closed. No further review is possible.");
            }
            if (!c.isRequiresDivisionHeadReview()) {
                return OperationResult.fail("This case does not require Division Head review. It is currently "
                        + c.getStatus() + " and has been routed elsewhere.");
            }
            if (c.isLockedByAnother(head.getUserId())) {
                return OperationResult.fail("The case is locked by another user (" + c.getLockedBy() + ").");
            }
            c.setLockedBy(head.getUserId());
            Stores.COMPLAINTS.writeAll(all);
            return OperationResult.ok("Case locked for your review.");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error: " + e.getMessage());
        }
    }

    /** Releases the lock taken by beginComplaintReview (Cancel / Back). */
    public void releaseComplaint(String ticketId) {
        try {
            ArrayList<ComplaintCase> all = Stores.COMPLAINTS.readAll();
            for (ComplaintCase c : all) {
                if (c.getTicketId().equals(ticketId) && head.getUserId().equals(c.getLockedBy())) {
                    c.setLockedBy(null);
                    Stores.COMPLAINTS.writeAll(all);
                }
            }
        } catch (StorageException ignored) {
            // releasing a lock is best effort
        }
    }

    /** Real-time validation of the review form. Returns field name -> error message (empty when valid). */
    public Map<String, String> validateComplaintReview(ComplaintReviewDecision decision, String comments, String action) {
        Map<String, String> errors = new LinkedHashMap<>();
        if (decision == null) {
            errors.put(FIELD_DECISION, "Select a review decision.");
        }
        validateCommon(errors, comments);
        if (decision != null && decision != ComplaintReviewDecision.APPROVE_FINDINGS
                && (action == null || action.isBlank())) {
            errors.put(FIELD_ACTION, "Specify the required action for this decision.");
        }
        return errors;
    }

    /** Event-11 to Event-14: final check, review record, status update, routing, history, audit. */
    public OperationResult submitComplaintReview(String ticketId, int loadedVersion,
                                                 ComplaintReviewDecision decision, String comments, String action) {
        Map<String, String> errors = validateComplaintReview(decision, comments, action);
        if (!errors.isEmpty()) {
            return OperationResult.fail(String.join("\n", errors.values()));
        }
        try {
            ArrayList<ComplaintCase> all = Stores.COMPLAINTS.readAll();
            ComplaintCase c = null;
            for (ComplaintCase candidate : all) {
                if (candidate.getTicketId().equals(ticketId)) {
                    c = candidate;
                }
            }
            if (c == null || c.getVersion() != loadedVersion || !c.isRequiresDivisionHeadReview()
                    || c.getStatus() == ComplaintStatus.CLOSED || c.isLockedByAnother(head.getUserId())) {
                return OperationResult.fail("The case was changed since it was loaded or is no longer available "
                        + "for review. The case view will be reloaded.");
            }
            String reviewId = String.format("CRV-%04d", Stores.COMPLAINT_REVIEWS.readAll().size() + 1);
            Stores.COMPLAINT_REVIEWS.add(new ComplaintReviewRecord(reviewId, ticketId, head.getUserId(),
                    decision.getLabel(), comments.trim(), action == null ? "" : action.trim()));

            ComplaintStatus old = c.getStatus();
            c.setStatus(decision.getResultingStatus());
            c.setRequiresDivisionHeadReview(false);
            c.setLockedBy(null);
            c.getCommunicationHistory().add("Division Head review (" + reviewId + "): " + decision.getLabel());
            c.touch();
            Stores.COMPLAINTS.writeAll(all);

            recordKeeper.writeStatusHistory(ticketId, old.getLabel(), c.getStatus().getLabel(), head,
                    decision.getLabel());
            if (decision != ComplaintReviewDecision.APPROVE_FINDINGS) {
                recordKeeper.sendNotification("QUEUE:" + decision.getNextQueue(), ticketId,
                        "Case " + ticketId + " routed to " + decision.getNextQueue() + ". Action: " + action.trim());
            }
            recordKeeper.sendNotification("CITIZEN:" + c.getCitizenName(), ticketId,
                    "The Division Head has reviewed your complaint " + ticketId + ". New status: "
                            + c.getStatus() + ".");
            recordKeeper.writeAudit(head, "COMPLAINT_REVIEW", ticketId, decision.getLabel() + " (" + reviewId + ")");
            return OperationResult.ok("Review " + reviewId + " recorded. Status is now " + c.getStatus()
                    + ". Next queue: " + decision.getNextQueue() + ".");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. The review was not saved: " + e.getMessage());
        }
    }

    // ======================================================= Goal-2: project

    public ArrayList<Project> searchProjects(String keyword, boolean includeAll) {
        String key = keyword == null ? "" : keyword.trim().toLowerCase();
        ArrayList<Project> result = new ArrayList<>();
        for (Project p : Stores.PROJECTS.readAll()) {
            if (!includeAll && !p.isRequiresDivisionHeadReview()) {
                continue;
            }
            if (!key.isEmpty()) {
                String text = (p.getProjectId() + " " + p.getTitle() + " " + p.getStatus()).toLowerCase();
                if (!text.contains(key)) {
                    continue;
                }
            }
            result.add(p);
        }
        result.sort(Comparator.comparing(Project::getProjectId));
        return result;
    }

    public Project findProject(String projectId) {
        for (Project p : Stores.PROJECTS.readAll()) {
            if (p.getProjectId().equals(projectId)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<ProjectReviewRecord> getProjectReviews(String projectId) {
        ArrayList<ProjectReviewRecord> result = new ArrayList<>();
        for (ProjectReviewRecord r : Stores.PROJECT_REVIEWS.readAll()) {
            if (r.getProjectId().equals(projectId)) {
                result.add(r);
            }
        }
        return result;
    }

    /** Event-3: verify that the project is available for Division Head review. */
    public OperationResult checkProjectAvailable(String projectId) {
        Project p = findProject(projectId);
        if (p == null) {
            return OperationResult.fail("Project " + projectId + " was not found.");
        }
        if (!p.isRequiresDivisionHeadReview() || p.getStatus() == ProjectStatus.APPROVED
                || p.getStatus() == ProjectStatus.REJECTED) {
            return OperationResult.fail("Project " + projectId + " is not available for review. Its status is "
                    + p.getStatus() + ".");
        }
        return OperationResult.ok("Available for review.");
    }

    public Map<String, String> validateProjectReview(ProjectReviewDecision decision, String comments, String action) {
        Map<String, String> errors = new LinkedHashMap<>();
        if (decision == null) {
            errors.put(FIELD_DECISION, "Select a review decision.");
        }
        validateCommon(errors, comments);
        if (decision != null && decision != ProjectReviewDecision.APPROVE && (action == null || action.isBlank())) {
            errors.put(FIELD_ACTION, "Specify the required action for this decision.");
        }
        return errors;
    }

    /** Event-5/6/7: final validation, version check, save review, update status, history, notification, audit. */
    public OperationResult submitProjectReview(String projectId, int loadedVersion,
                                               ProjectReviewDecision decision, String comments, String action) {
        Map<String, String> errors = validateProjectReview(decision, comments, action);
        if (!errors.isEmpty()) {
            return OperationResult.fail(String.join("\n", errors.values()));
        }
        try {
            ArrayList<Project> all = Stores.PROJECTS.readAll();
            Project p = null;
            for (Project candidate : all) {
                if (candidate.getProjectId().equals(projectId)) {
                    p = candidate;
                }
            }
            if (p == null || p.getVersion() != loadedVersion || !p.isRequiresDivisionHeadReview()) {
                return OperationResult.fail("The project has changed since it was loaded. Please reload it.");
            }
            String reviewId = String.format("PRV-%04d", Stores.PROJECT_REVIEWS.readAll().size() + 1);
            Stores.PROJECT_REVIEWS.add(new ProjectReviewRecord(reviewId, projectId, head.getUserId(),
                    decision.getLabel(), comments.trim(), action == null ? "" : action.trim()));

            ProjectStatus old = p.getStatus();
            p.setStatus(decision.getResultingStatus());
            p.setRequiresDivisionHeadReview(false);
            p.touch();
            Stores.PROJECTS.writeAll(all);

            recordKeeper.writeStatusHistory(projectId, old.getLabel(), p.getStatus().getLabel(), head,
                    decision.getLabel());
            recordKeeper.sendNotification("QUEUE:Project Management Office", projectId,
                    "Project " + projectId + " reviewed: " + decision.getLabel() + ".");
            recordKeeper.writeAudit(head, "PROJECT_REVIEW", projectId, decision.getLabel() + " (" + reviewId + ")");
            return OperationResult.ok("Review " + reviewId + " recorded. Project status is now " + p.getStatus() + ".");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. The review was not saved: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------ helpers

    private void validateCommon(Map<String, String> errors, String comments) {
        if (comments == null || comments.trim().isEmpty()) {
            errors.put(FIELD_COMMENTS, "Review comments are required.");
        } else if (comments.trim().length() < MIN_COMMENT_LENGTH) {
            errors.put(FIELD_COMMENTS, "Comments must be at least " + MIN_COMMENT_LENGTH + " characters ("
                    + comments.trim().length() + " entered).");
        }
    }

    /** Convenience for controllers: all complaint decisions / project decisions as lists. */
    public List<ComplaintReviewDecision> complaintDecisions() { return List.of(ComplaintReviewDecision.values()); }
    public List<ProjectReviewDecision> projectDecisions() { return List.of(ProjectReviewDecision.values()); }
}
