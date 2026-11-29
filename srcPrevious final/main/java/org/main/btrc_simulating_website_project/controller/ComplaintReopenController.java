package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-8 Goal-3: Complaint Case Reopening. */
public class ComplaintReopenController extends GoalWorkspaceController {
    private final DivisionOversightService service = new DivisionOversightService(Session.getDivisionHead());

    @Override protected String getTitle() { return "Goal-3: Complaint Case Reopening"; }
    @Override protected String getDescription() {
        return "Reopen a Closed complaint for further investigation. A case can be reopened within "
                + DivisionOversightService.REOPEN_WINDOW_DAYS + " days of closing and at most "
                + DivisionOversightService.MAX_REOPENS + " times.";
    }
    @Override protected boolean isLicensingGoal() { return false; }
    @Override protected List<String> getColumns() {
        return List.of("Ticket ID", "Citizen", "Category", "Operator", "Priority", "Closed On", "Times Reopened");
    }
    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (ComplaintCase c : service.closedCases(keyword)) {
            rows.add(new GoalRow(c, c.getTicketId(), c.getCitizenName(), c.getCategory(), Stores.operatorName(c.getOperatorId()),
                    c.getPriority(), service.closedOn(c).toString(), String.valueOf(service.reopenCount(c.getTicketId()))));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) {
        ComplaintCase c = row.as();
        return c.getTicketId() + " - " + c.getCategory() + "\n" + c.getDescription() + "\nFindings: " + Formats.text(c.getInvestigationFindings())
                + "\nCommunication history:\n  " + String.join("\n  ", c.getCommunicationHistory());
    }
    @Override protected List<String> getDecisions(GoalRow row) { return List.of("Reopen Case"); }
    @Override protected int getMinReasonLength(String decision) { return DivisionOversightService.MIN_TEXT_LENGTH; }
    @Override protected String getReasonLabel() { return "Reason for reopening"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        return service.reopenCase(row.<ComplaintCase>as().getTicketId(), reason);
    }
}
