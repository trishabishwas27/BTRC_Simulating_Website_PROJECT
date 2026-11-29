package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.ComplaintCase;
import org.main.btrc_simulating_website_project.model.ComplaintReviewRecord;
import org.main.btrc_simulating_website_project.model.ComplaintSlaItem;
import org.main.btrc_simulating_website_project.model.ComplaintStatus;
import org.main.btrc_simulating_website_project.model.DivisionHead;
import org.main.btrc_simulating_website_project.model.NotificationRecord;
import org.main.btrc_simulating_website_project.model.Operator;
import org.main.btrc_simulating_website_project.model.OperatorComplaintStats;
import org.main.btrc_simulating_website_project.model.Project;
import org.main.btrc_simulating_website_project.model.ProjectReviewRecord;
import org.main.btrc_simulating_website_project.model.ProjectStatus;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

/**
 * Business logic of User-8 Goals 3 to 8:
 * Goal-3 Complaint Reopening, Goal-4 Corrective Action Follow-up, Goal-5 Project Extension Review,
 * Goal-6 Operator Complaint Analysis, Goal-7 Review Deadline (SLA) Monitoring, Goal-8 Division Performance Report.
 */
public class DivisionOversightService {

    public static final int REOPEN_WINDOW_DAYS = 60;
    public static final int MAX_REOPENS = 2;
    public static final int COMPLIANCE_PERIOD_DAYS = 14;
    public static final int MAX_EXTENSION_DAYS = 180;
    public static final int MIN_TEXT_LENGTH = 20;
    public static final int WARNING_MIN_COMPLAINTS = 2;
    public static final int FLAG_MIN_COMPLAINTS = 3;
    public static final int FLAG_MIN_HIGH_PRIORITY = 2;
    public static final int RECOMMENDATION_GAP_DAYS = 30;
    public static final List<String> PERIODS = List.of("All time", "Last 30 days", "Last 90 days");
    public static final List<String> OPERATOR_FILTERS =
            List.of("All operators", "2 or more complaints", "Operators with active cases");

    private final DivisionHead head;
    private final RecordKeeper recordKeeper = new RecordKeeper();

    public DivisionOversightService(DivisionHead head) {
        this.head = head;
    }

    private String textProblem(String text) {
        if (text == null || text.trim().length() < MIN_TEXT_LENGTH) {
            return "Enter at least " + MIN_TEXT_LENGTH + " characters.";
        }
        return null;
    }

    /** Reads the complaints, lets the action change one of them and saves them (all or nothing). */
    private OperationResult changeComplaint(String ticketId, Function<ComplaintCase, String> action) {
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
            String message = action.apply(c);
            if (message.startsWith("!")) {
                return OperationResult.fail(message.substring(1));
            }
            c.touch();
            Stores.COMPLAINTS.writeAll(all);
            return OperationResult.ok(message);
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. Nothing was saved: " + e.getMessage());
        }
    }

    private LocalDateTime lastChangeTo(String referenceId, String status, LocalDateTime fallback) {
        LocalDateTime found = fallback;
        for (StatusHistoryEntry h : recordKeeper.getStatusHistory(referenceId)) {
            if (h.getNewStatus().equals(status)) {
                found = h.getChangedAt();
            }
        }
        return found;
    }

    // ------------------------------------------------------- Goal-3 reopening

    public ArrayList<ComplaintCase> closedCases(String keyword) {
        String key = keyword == null ? "" : keyword.trim().toLowerCase();
        ArrayList<ComplaintCase> result = new ArrayList<>();
        for (ComplaintCase c : Stores.COMPLAINTS.readAll()) {
            String text = (c.getTicketId() + " " + c.getCitizenName() + " " + c.getCategory() + " "
                    + Stores.operatorName(c.getOperatorId())).toLowerCase();
            if (c.getStatus() == ComplaintStatus.CLOSED && (key.isEmpty() || text.contains(key))) {
                result.add(c);
            }
        }
        result.sort(Comparator.comparing(ComplaintCase::getDateFiled));
        return result;
    }

    public LocalDate closedOn(ComplaintCase c) {
        return lastChangeTo(c.getTicketId(), ComplaintStatus.CLOSED.getLabel(), c.getDateFiled().atStartOfDay()).toLocalDate();
    }

    public int reopenCount(String ticketId) {
        int n = 0;
        for (StatusHistoryEntry h : recordKeeper.getStatusHistory(ticketId)) {
            if (h.getNote() != null && h.getNote().startsWith("Reopened")) {
                n++;
            }
        }
        return n;
    }

    public OperationResult reopenCase(String ticketId, String reason) {
        String problem = textProblem(reason);
        if (problem != null) {
            return OperationResult.fail("The reopening reason: " + problem);
        }
        OperationResult result = changeComplaint(ticketId, c -> {
            if (c.getStatus() != ComplaintStatus.CLOSED) {
                return "!Only a Closed case can be reopened. This case is " + c.getStatus() + ".";
            }
            long days = ChronoUnit.DAYS.between(closedOn(c), LocalDate.now());
            if (days > REOPEN_WINDOW_DAYS) {
                return "!The case was closed " + days + " days ago. Cases can only be reopened within "
                        + REOPEN_WINDOW_DAYS + " days of closing.";
            }
            if (reopenCount(c.getTicketId()) >= MAX_REOPENS) {
                return "!The case has already been reopened " + MAX_REOPENS + " times.";
            }
            c.setStatus(ComplaintStatus.UNDER_INVESTIGATION);
            c.setRequiresDivisionHeadReview(false);
            c.getCommunicationHistory().add(LocalDate.now() + ": Case reopened by the Division Head. " + reason.trim());
            recordKeeper.writeStatusHistory(ticketId, "Closed", "Under Investigation", head, "Reopened: " + reason.trim());
            recordKeeper.sendNotification("QUEUE:Investigation Queue", ticketId, "Case " + ticketId
                    + " was reopened for further investigation. " + reason.trim());
            recordKeeper.sendNotification("CITIZEN:" + c.getCitizenName(), ticketId,
                    "Your complaint " + ticketId + " has been reopened for further investigation.");
            recordKeeper.writeAudit(head, "REOPEN_COMPLAINT", ticketId, reason.trim());
            return "Case " + ticketId + " reopened and sent to the Investigation Queue. The citizen was notified.";
        });
        return result;
    }

    // ------------------------------------------------ Goal-4 corrective action

    public ArrayList<ComplaintCase> actionRequiredCases() {
        ArrayList<ComplaintCase> result = new ArrayList<>();
        for (ComplaintCase c : Stores.COMPLAINTS.readAll()) {
            if (c.getStatus() == ComplaintStatus.ACTION_REQUIRED) {
                result.add(c);
            }
        }
        result.sort(Comparator.comparing(ComplaintCase::getDateFiled));
        return result;
    }

    public ComplaintReviewRecord latestReview(String ticketId) {
        ComplaintReviewRecord latest = null;
        for (ComplaintReviewRecord r : Stores.COMPLAINT_REVIEWS.readAll()) {
            if (r.getTicketId().equals(ticketId)
                    && (latest == null || r.getReviewedAt().isAfter(latest.getReviewedAt()))) {
                latest = r;
            }
        }
        return latest;
    }

    public long daysSinceReview(String ticketId) {
        ComplaintReviewRecord r = latestReview(ticketId);
        return r == null ? 0 : ChronoUnit.DAYS.between(r.getReviewedAt().toLocalDate(), LocalDate.now());
    }

    public OperationResult verifyAction(String ticketId, boolean complied, String finding) {
        String problem = textProblem(finding);
        if (problem != null) {
            return OperationResult.fail("The verification finding: " + problem);
        }
        return changeComplaint(ticketId, c -> {
            if (c.getStatus() != ComplaintStatus.ACTION_REQUIRED) {
                return "!The case is no longer waiting for corrective action.";
            }
            if (complied) {
                c.setStatus(ComplaintStatus.CLOSED);
                recordKeeper.writeStatusHistory(ticketId, "Action Required", "Closed", head,
                        "Corrective action verified. " + finding.trim());
                recordKeeper.sendNotification("CITIZEN:" + c.getCitizenName(), ticketId,
                        "The operator completed the corrective action. Complaint " + ticketId + " is closed.");
                recordKeeper.writeAudit(head, "ACTION_VERIFIED", ticketId, finding.trim());
                return "Corrective action verified. Case " + ticketId + " is closed.";
            }
            long days = daysSinceReview(ticketId);
            if (days < COMPLIANCE_PERIOD_DAYS) {
                return "!The operator still has " + (COMPLIANCE_PERIOD_DAYS - days)
                        + " day(s) of the " + COMPLIANCE_PERIOD_DAYS + "-day compliance period left.";
            }
            c.setStatus(ComplaintStatus.ESCALATED_TO_DIRECTOR);
            recordKeeper.writeStatusHistory(ticketId, "Action Required", "Escalated to Director", head,
                    "Operator did not comply. " + finding.trim());
            recordKeeper.sendNotification("QUEUE:Director Queue", ticketId,
                    "Case " + ticketId + " escalated: the operator did not complete the corrective action.");
            recordKeeper.writeAudit(head, "ACTION_NOT_COMPLIED", ticketId, finding.trim());
            return "Operator did not comply. Case " + ticketId + " escalated to the Director Queue.";
        });
    }

    // ------------------------------------------------ Goal-5 project extension

    public ArrayList<Project> extensionRequests() {
        ArrayList<Project> result = new ArrayList<>();
        for (Project p : Stores.PROJECTS.readAll()) {
            if (p.isExtensionRequested()) {
                result.add(p);
            }
        }
        result.sort(Comparator.comparing(Project::getProjectId));
        return result;
    }

    public OperationResult decideExtension(String projectId, boolean approve, String reason) {
        String problem = textProblem(reason);
        if (problem != null) {
            return OperationResult.fail("The decision reason: " + problem);
        }
        try {
            ArrayList<Project> all = Stores.PROJECTS.readAll();
            Project p = null;
            for (Project candidate : all) {
                if (candidate.getProjectId().equals(projectId)) {
                    p = candidate;
                }
            }
            if (p == null || !p.isExtensionRequested()) {
                return OperationResult.fail("There is no open extension request for " + projectId + ".");
            }
            String message;
            if (approve) {
                long extra = ChronoUnit.DAYS.between(p.getEndDate(), p.getRequestedEndDate());
                if (extra <= 0) {
                    return OperationResult.fail("The requested date is not after the current end date.");
                }
                if (extra > MAX_EXTENSION_DAYS) {
                    return OperationResult.fail("The request asks for " + extra + " extra days. The maximum "
                            + "extension is " + MAX_EXTENSION_DAYS + " days. Reject it or ask for a shorter extension.");
                }
                LocalDate oldEnd = p.getEndDate();
                p.setEndDate(p.getRequestedEndDate());
                p.clearExtensionRequest();
                recordKeeper.writeStatusHistory(projectId, p.getStatus().getLabel(), p.getStatus().getLabel(), head,
                        "Extension approved: end date " + oldEnd + " -> " + p.getEndDate() + ". " + reason.trim());
                message = "Extension approved. The new end date of " + projectId + " is " + p.getEndDate() + ".";
            } else {
                p.clearExtensionRequest();
                recordKeeper.writeStatusHistory(projectId, p.getStatus().getLabel(), p.getStatus().getLabel(), head,
                        "Extension rejected. " + reason.trim());
                message = "Extension request of " + projectId + " rejected.";
            }
            p.touch();
            Stores.PROJECTS.writeAll(all);
            recordKeeper.sendNotification("QUEUE:Project Management Office", projectId, message);
            recordKeeper.writeAudit(head, approve ? "EXTENSION_APPROVED" : "EXTENSION_REJECTED", projectId, reason.trim());
            return OperationResult.ok(message);
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. Nothing was saved: " + e.getMessage());
        }
    }

    // ------------------------------------------ Goal-6 operator complaint analysis

    public ArrayList<OperatorComplaintStats> operatorStats(String filter) {
        ArrayList<ComplaintCase> cases = Stores.COMPLAINTS.readAll();
        ArrayList<OperatorComplaintStats> result = new ArrayList<>();
        for (Operator op : Stores.OPERATORS.readAll()) {
            int total = 0, active = 0, high = 0, closed = 0;
            for (ComplaintCase c : cases) {
                if (!c.getOperatorId().equals(op.getOperatorId())) {
                    continue;
                }
                total++;
                if (c.getStatus() == ComplaintStatus.CLOSED) {
                    closed++;
                } else {
                    active++;
                }
                if ("High".equals(c.getPriority())) {
                    high++;
                }
            }
            boolean show = filter == null || filter.equals("All operators")
                    || (filter.startsWith("2") && total >= 2) || (filter.startsWith("Operators") && active > 0);
            if (show && total > 0) {
                result.add(new OperatorComplaintStats(op.getOperatorId(), op.getName(), total, active, high, closed));
            }
        }
        result.sort(Comparator.comparingInt(OperatorComplaintStats::getTotal).reversed());
        return result;
    }

    private boolean recommendedRecently(String operatorId, String prefix) {
        LocalDateTime limit = LocalDateTime.now().minusDays(RECOMMENDATION_GAP_DAYS);
        for (NotificationRecord n : Stores.NOTIFICATIONS.readAll()) {
            if (operatorId.equals(n.getReferenceId()) && n.getMessage().startsWith(prefix) && n.getSentAt().isAfter(limit)) {
                return true;
            }
        }
        return false;
    }

    public OperationResult recommendWarning(String operatorId, String reason) {
        return recommend(operatorId, reason, "Warning recommended", "QUEUE:Warning Issuance (U3-3)",
                WARNING_MIN_COMPLAINTS, 0);
    }

    public OperationResult recommendRepeatOffenderFlag(String operatorId, String reason) {
        return recommend(operatorId, reason, "Repeat-offender flag recommended", "QUEUE:Repeat-Offender Flagging (U3-7)",
                FLAG_MIN_COMPLAINTS, FLAG_MIN_HIGH_PRIORITY);
    }

    private OperationResult recommend(String operatorId, String reason, String prefix, String queue,
                                      int minComplaints, int minHigh) {
        String problem = textProblem(reason);
        if (problem != null) {
            return OperationResult.fail("The recommendation reason: " + problem);
        }
        try {
            OperatorComplaintStats stats = null;
            for (OperatorComplaintStats s : operatorStats(null)) {
                if (s.getOperatorId().equals(operatorId)) {
                    stats = s;
                }
            }
            if (stats == null || stats.getTotal() < minComplaints || stats.getHighPriority() < minHigh) {
                return OperationResult.fail("Not enough evidence: this recommendation needs at least " + minComplaints
                        + " complaints" + (minHigh > 0 ? " including " + minHigh + " high priority ones" : "") + ".");
            }
            if (recommendedRecently(operatorId, prefix)) {
                return OperationResult.fail("A similar recommendation was already sent in the last "
                        + RECOMMENDATION_GAP_DAYS + " days.");
            }
            recordKeeper.sendNotification(queue, operatorId, prefix + " for " + stats.getOperatorName() + " ("
                    + stats.getTotal() + " complaints, " + stats.getHighPriority() + " high priority). " + reason.trim());
            recordKeeper.writeAudit(head, prefix.toUpperCase().replace(' ', '_').replace('-', '_'), operatorId, reason.trim());
            return OperationResult.ok("Recommendation sent to " + queue.substring(6) + ".");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------- Goal-7 SLA monitoring

    public static int slaDaysFor(String priority) {
        return switch (priority) {
            case "High" -> 3;
            case "Medium" -> 5;
            default -> 7;
        };
    }

    public ArrayList<ComplaintSlaItem> waitingCases(boolean overdueOnly) {
        ArrayList<ComplaintSlaItem> result = new ArrayList<>();
        for (ComplaintCase c : Stores.COMPLAINTS.readAll()) {
            if (!c.isRequiresDivisionHeadReview() || c.getStatus() == ComplaintStatus.CLOSED) {
                continue;
            }
            LocalDateTime since = lastChangeTo(c.getTicketId(), ComplaintStatus.ESCALATED.getLabel(),
                    c.getDateFiled().atStartOfDay());
            ComplaintSlaItem item = new ComplaintSlaItem(c, ChronoUnit.DAYS.between(since.toLocalDate(), LocalDate.now()),
                    slaDaysFor(c.getPriority()));
            if (!overdueOnly || item.isOverdue()) {
                result.add(item);
            }
        }
        result.sort(Comparator.comparingLong(ComplaintSlaItem::getDaysWaiting).reversed());
        return result;
    }

    public OperationResult sendOverdueNotice(String ticketId) {
        for (ComplaintSlaItem item : waitingCases(false)) {
            if (item.getComplaint().getTicketId().equals(ticketId)) {
                if (!item.isOverdue()) {
                    return OperationResult.fail("The case is still within its " + item.getSlaDays() + "-day review deadline.");
                }
                recordKeeper.sendNotification("QUEUE:Complaint Investigation", ticketId, "Overdue notice: case " + ticketId
                        + " has waited " + item.getDaysWaiting() + " days (deadline " + item.getSlaDays() + " days).");
                recordKeeper.writeAudit(head, "OVERDUE_NOTICE", ticketId, item.getDaysWaiting() + " days waiting");
                return OperationResult.ok("Overdue notice sent for " + ticketId + ".");
            }
        }
        return OperationResult.fail("The case is no longer waiting for Division Head review.");
    }

    public OperationResult escalateOverdue(String ticketId, String reason) {
        String problem = textProblem(reason);
        if (problem != null) {
            return OperationResult.fail("The escalation reason: " + problem);
        }
        ComplaintSlaItem found = null;
        for (ComplaintSlaItem item : waitingCases(false)) {
            if (item.getComplaint().getTicketId().equals(ticketId)) {
                found = item;
            }
        }
        if (found == null) {
            return OperationResult.fail("The case is no longer waiting for Division Head review.");
        }
        if (!found.isSeverelyOverdue()) {
            return OperationResult.fail("Escalation is only possible after twice the deadline ("
                    + found.getSlaDays() * 2 + " days). The case has waited " + found.getDaysWaiting() + " days.");
        }
        return changeComplaint(ticketId, c -> {
            c.setStatus(ComplaintStatus.ESCALATED_TO_DIRECTOR);
            c.setRequiresDivisionHeadReview(false);
            recordKeeper.writeStatusHistory(ticketId, "Escalated", "Escalated to Director", head,
                    "Overdue escalation. " + reason.trim());
            recordKeeper.sendNotification("QUEUE:Director Queue", ticketId,
                    "Case " + ticketId + " escalated because the review deadline was missed.");
            recordKeeper.writeAudit(head, "OVERDUE_ESCALATION", ticketId, reason.trim());
            return "Case " + ticketId + " escalated to the Director Queue.";
        });
    }

    // ----------------------------------------------------------- Goal-8 report

    public List<String[]> performanceReport(String period) {
        LocalDate from = "Last 30 days".equals(period) ? LocalDate.now().minusDays(30)
                : "Last 90 days".equals(period) ? LocalDate.now().minusDays(90) : LocalDate.MIN;
        List<String[]> rows = new ArrayList<>();
        ArrayList<ComplaintCase> cases = Stores.COMPLAINTS.readAll();
        cases.removeIf(c -> c.getDateFiled().isBefore(from));
        rows.add(new String[]{"Complaints", "Total cases", String.valueOf(cases.size())});
        for (ComplaintStatus status : ComplaintStatus.values()) {
            int n = 0;
            for (ComplaintCase c : cases) {
                if (c.getStatus() == status) {
                    n++;
                }
            }
            rows.add(new String[]{"Complaints", status.getLabel(), String.valueOf(n)});
        }
        rows.add(new String[]{"Complaints", "Overdue for review (SLA)", String.valueOf(waitingCases(true).size())});
        int reviews = 0;
        for (ComplaintReviewRecord r : Stores.COMPLAINT_REVIEWS.readAll()) {
            if (!r.getReviewedAt().toLocalDate().isBefore(from)) {
                reviews++;
            }
        }
        rows.add(new String[]{"Reviews", "Complaint reviews recorded", String.valueOf(reviews)});
        int projectReviews = 0;
        for (ProjectReviewRecord r : Stores.PROJECT_REVIEWS.readAll()) {
            if (!r.getReviewedAt().toLocalDate().isBefore(from)) {
                projectReviews++;
            }
        }
        rows.add(new String[]{"Reviews", "Project reviews recorded", String.valueOf(projectReviews)});
        ArrayList<Project> projects = Stores.PROJECTS.readAll();
        for (ProjectStatus status : ProjectStatus.values()) {
            int n = 0;
            for (Project p : projects) {
                if (p.getStatus() == status) {
                    n++;
                }
            }
            rows.add(new String[]{"Projects", status.getLabel(), String.valueOf(n)});
        }
        int extensions = 0;
        for (Project p : projects) {
            if (p.isExtensionRequested()) {
                extensions++;
            }
        }
        rows.add(new String[]{"Projects", "Open extension requests", String.valueOf(extensions)});
        return rows;
    }

    public OperationResult exportReport(String period, List<String[]> rows) {
        try {
            Path file = ReportWriter.write("division_performance_report", "BTRC Division Performance Report (" + period + ")",
                    List.of("Section", "Item", "Count"), rows);
            recordKeeper.writeAudit(head, "EXPORT_REPORT", "DIVISION_REPORT", file.toString());
            return OperationResult.ok("Report saved to " + file.toAbsolutePath());
        } catch (StorageException e) {
            return OperationResult.fail(e.getMessage());
        }
    }
}
