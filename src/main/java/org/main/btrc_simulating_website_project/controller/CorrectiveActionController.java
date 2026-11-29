package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-8 Goal-4: Corrective Action Follow-up. */
public class CorrectiveActionController extends GoalWorkspaceController {
    private final DivisionOversightService service = new DivisionOversightService(Session.getDivisionHead());

    @Override protected String getTitle() { return "Goal-4: Corrective Action Follow-up"; }
    @Override protected String getDescription() {
        return "Check cases where the operator was ordered to take corrective action. Close the case when the action is verified, "
                + "or escalate to the Director when the " + DivisionOversightService.COMPLIANCE_PERIOD_DAYS
                + "-day compliance period has passed without compliance.";
    }
    @Override protected boolean isLicensingGoal() { return false; }
    @Override protected boolean hasSearchText() { return false; }
    @Override protected List<String> getColumns() {
        return List.of("Ticket ID", "Operator", "Required Action", "Reviewed On", "Days Since Review", "Compliance Period");
    }
    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (ComplaintCase c : service.actionRequiredCases()) {
            ComplaintReviewRecord r = service.latestReview(c.getTicketId());
            long days = service.daysSinceReview(c.getTicketId());
            rows.add(new GoalRow(c, c.getTicketId(), Stores.operatorName(c.getOperatorId()),
                    r == null ? "-" : Formats.text(r.getRequiredAction()), r == null ? "-" : r.getReviewedAt().toLocalDate().toString(),
                    String.valueOf(days), days >= DivisionOversightService.COMPLIANCE_PERIOD_DAYS ? "Elapsed" : "Running"));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) {
        ComplaintCase c = row.as();
        ComplaintReviewRecord r = service.latestReview(c.getTicketId());
        return c.getTicketId() + " - " + c.getCategory() + " (" + Stores.operatorName(c.getOperatorId()) + ")\n"
                + (r == null ? "No review record." : "Division Head review: " + r.getDecision() + "\nComments: " + r.getComments()
                + "\nRequired action: " + r.getRequiredAction());
    }
    @Override protected List<String> getDecisions(GoalRow row) {
        return List.of("Action Verified - Close Case", "Action Not Complied - Escalate to Director");
    }
    @Override protected int getMinReasonLength(String decision) { return DivisionOversightService.MIN_TEXT_LENGTH; }
    @Override protected String getReasonLabel() { return "Verification finding"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        return service.verifyAction(row.<ComplaintCase>as().getTicketId(), decision.startsWith("Action Verified"), reason);
    }
}
