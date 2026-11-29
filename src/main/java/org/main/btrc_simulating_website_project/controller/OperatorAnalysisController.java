package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-8 Goal-6: Operator Complaint Analysis. */
public class OperatorAnalysisController extends GoalWorkspaceController {
    private final DivisionOversightService service = new DivisionOversightService(Session.getDivisionHead());

    @Override protected String getTitle() { return "Goal-6: Operator Complaint Analysis"; }
    @Override protected String getDescription() {
        return "Compare complaint figures per operator. When the evidence is strong enough, recommend a warning (U3-3) "
                + "or a repeat-offender flag (U3-7) to the responsible team.";
    }
    @Override protected boolean isLicensingGoal() { return false; }
    @Override protected boolean hasSearchText() { return false; }
    @Override protected List<String> getColumns() {
        return List.of("Operator", "Total Complaints", "Active", "High Priority", "Closed");
    }
    @Override protected List<String> getFilters() { return DivisionOversightService.OPERATOR_FILTERS; }
    @Override protected String getFilterLabel() { return "Show"; }
    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (OperatorComplaintStats s : service.operatorStats(filter)) {
            rows.add(new GoalRow(s, s.getOperatorName(), String.valueOf(s.getTotal()), String.valueOf(s.getActive()),
                    String.valueOf(s.getHighPriority()), String.valueOf(s.getClosed())));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) {
        OperatorComplaintStats s = row.as();
        return s.getOperatorName() + "\nWarning recommendation needs " + DivisionOversightService.WARNING_MIN_COMPLAINTS
                + "+ complaints (this operator: " + s.getTotal() + ").\nRepeat-offender recommendation needs "
                + DivisionOversightService.FLAG_MIN_COMPLAINTS + "+ complaints with " + DivisionOversightService.FLAG_MIN_HIGH_PRIORITY
                + "+ high priority (this operator: " + s.getTotal() + " / " + s.getHighPriority() + ").";
    }
    @Override protected List<String> getDecisions(GoalRow row) { return List.of("Recommend Warning", "Recommend Repeat-Offender Flag"); }
    @Override protected int getMinReasonLength(String decision) { return DivisionOversightService.MIN_TEXT_LENGTH; }
    @Override protected String getReasonLabel() { return "Reason for the recommendation"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        String id = row.<OperatorComplaintStats>as().getOperatorId();
        return decision.endsWith("Warning") ? service.recommendWarning(id, reason) : service.recommendRepeatOffenderFlag(id, reason);
    }
}
