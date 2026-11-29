package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-8 Goal-7: Review Deadline (SLA) Monitoring. */
public class ReviewDeadlineController extends GoalWorkspaceController {
    private final DivisionOversightService service = new DivisionOversightService(Session.getDivisionHead());

    @Override protected String getTitle() { return "Goal-7: Review Deadline Monitoring"; }
    @Override protected String getDescription() {
        return "Escalated complaints must be reviewed within 3 days (High), 5 days (Medium) or 7 days (Low). Send an overdue notice for late cases, "
                + "or escalate a case to the Director when it has waited twice as long as its deadline.";
    }
    @Override protected boolean isLicensingGoal() { return false; }
    @Override protected boolean hasSearchText() { return false; }
    @Override protected List<String> getColumns() {
        return List.of("Ticket ID", "Citizen", "Priority", "Days Waiting", "Deadline (days)", "Deadline Status");
    }
    @Override protected List<String> getFilters() { return List.of("All waiting cases", "Overdue only"); }
    @Override protected String getFilterLabel() { return "Show"; }
    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (ComplaintSlaItem i : service.waitingCases("Overdue only".equals(filter))) {
            ComplaintCase c = i.getComplaint();
            rows.add(new GoalRow(i, c.getTicketId(), c.getCitizenName(), c.getPriority(), String.valueOf(i.getDaysWaiting()),
                    String.valueOf(i.getSlaDays()), i.isSeverelyOverdue() ? "Severely overdue" : i.isOverdue() ? "Overdue" : "Within deadline"));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) {
        ComplaintSlaItem i = row.as();
        ComplaintCase c = i.getComplaint();
        return c.getTicketId() + " - " + c.getCategory() + " (" + Stores.operatorName(c.getOperatorId()) + ")\n" + c.getDescription()
                + "\nWaiting " + i.getDaysWaiting() + " days; deadline " + i.getSlaDays() + " days.";
    }
    @Override protected List<String> getDecisions(GoalRow row) {
        ComplaintSlaItem i = row.as();
        List<String> decisions = new ArrayList<>();
        if (i.isOverdue()) decisions.add("Send Overdue Notice");
        if (i.isSeverelyOverdue()) decisions.add("Escalate to Director");
        return decisions;
    }
    @Override protected String noActionMessage(GoalRow row) { return "The case is still within its review deadline."; }
    @Override protected int getMinReasonLength(String decision) { return decision.startsWith("Send") ? 0 : DivisionOversightService.MIN_TEXT_LENGTH; }
    @Override protected String getReasonLabel() { return "Reason / note"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        String id = row.<ComplaintSlaItem>as().getComplaint().getTicketId();
        return decision.startsWith("Send") ? service.sendOverdueNotice(id) : service.escalateOverdue(id, reason);
    }
}
