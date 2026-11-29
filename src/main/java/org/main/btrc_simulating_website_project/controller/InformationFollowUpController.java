package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-7 Goal-7: Information Request Follow-up. */
public class InformationFollowUpController extends GoalWorkspaceController {
    private final LicenseOversightService service = new LicenseOversightService(Session.getLicensingOfficer());

    @Override protected String getTitle() { return "Goal-7: Information Request Follow-up"; }
    @Override protected String getDescription() {
        return "Follow up requests that are waiting for additional information from the operator: record the information "
                + "when it arrives, remind the operator before the deadline, or reject the request after the deadline.";
    }
    @Override protected boolean isLicensingGoal() { return true; }
    @Override protected List<String> getColumns() {
        return List.of("Request ID", "Operator", "Type", "Requested Items", "Deadline", "Days Left");
    }

    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        String key = keyword == null ? "" : keyword.trim().toLowerCase();
        List<GoalRow> rows = new ArrayList<>();
        for (LicenseApplication a : service.pendingInformationRequests()) {
            String operator = Stores.operatorName(a.getOperatorId());
            if (!key.isEmpty() && !(a.getRequestId() + " " + operator).toLowerCase().contains(key)) continue;
            long left = a.getInfoDeadline() == null ? 0 : ChronoUnit.DAYS.between(LocalDate.now(), a.getInfoDeadline());
            rows.add(new GoalRow(a, a.getRequestId(), operator, a.getRequestType().getLabel(),
                    Formats.text(a.getRequestedItems()).replace('\n', ';'), Formats.date(a.getInfoDeadline()),
                    left < 0 ? left + " (overdue)" : String.valueOf(left)));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) {
        LicenseApplication a = row.as();
        return "Request " + a.getRequestId() + " (" + a.getRequestType() + ") of " + Stores.operatorName(a.getOperatorId())
                + "\nRequested items: " + Formats.text(a.getRequestedItems()) + "\nDeadline: " + Formats.date(a.getInfoDeadline())
                + "\nResponse timer started: " + Formats.dateTime(a.getResponseTimerStart());
    }
    @Override protected List<String> getDecisions(GoalRow row) {
        LicenseApplication a = row.as();
        List<String> decisions = new ArrayList<>(List.of("Record Information Received", "Send Deadline Reminder"));
        if (a.getInfoDeadline() != null && a.getInfoDeadline().isBefore(LocalDate.now())) decisions.add("Reject - Deadline Missed");
        return decisions;
    }
    @Override protected int getMinReasonLength(String decision) { return decision.startsWith("Send") ? 0 : 10; }
    @Override protected String getReasonLabel() { return "Note"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        String id = row.<LicenseApplication>as().getRequestId();
        if (decision.startsWith("Record")) return service.recordInformationReceived(id, reason);
        if (decision.startsWith("Send")) return service.sendInformationReminder(id);
        return service.rejectOverdue(id, reason);
    }
}
