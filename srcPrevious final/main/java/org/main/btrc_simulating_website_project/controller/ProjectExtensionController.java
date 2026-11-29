package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-8 Goal-5: Project Extension Review. */
public class ProjectExtensionController extends GoalWorkspaceController {
    private final DivisionOversightService service = new DivisionOversightService(Session.getDivisionHead());

    @Override protected String getTitle() { return "Goal-5: Project Extension Review"; }
    @Override protected String getDescription() {
        return "Approve or reject requests to extend a project's end date. An extension can be at most "
                + DivisionOversightService.MAX_EXTENSION_DAYS + " days.";
    }
    @Override protected boolean isLicensingGoal() { return false; }
    @Override protected boolean hasSearchText() { return false; }
    @Override protected List<String> getColumns() {
        return List.of("Project ID", "Title", "Current End", "Requested End", "Extra Days");
    }
    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (Project p : service.extensionRequests()) {
            rows.add(new GoalRow(p, p.getProjectId(), p.getTitle(), p.getEndDate().toString(), p.getRequestedEndDate().toString(),
                    String.valueOf(ChronoUnit.DAYS.between(p.getEndDate(), p.getRequestedEndDate()))));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) {
        Project p = row.as();
        return p.getProjectId() + " - " + p.getTitle() + "\nStatus: " + p.getStatus() + ", progress " + p.getProgressPercent() + "%"
                + "\nSchedule: " + p.getStartDate() + " to " + p.getEndDate() + "\nRequested new end date: " + p.getRequestedEndDate()
                + "\nReason given by the project team: " + Formats.text(p.getExtensionReason());
    }
    @Override protected List<String> getDecisions(GoalRow row) { return List.of("Approve Extension", "Reject Extension"); }
    @Override protected int getMinReasonLength(String decision) { return DivisionOversightService.MIN_TEXT_LENGTH; }
    @Override protected String getReasonLabel() { return "Reason for the decision"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        return service.decideExtension(row.<Project>as().getProjectId(), decision.startsWith("Approve"), reason);
    }
}
