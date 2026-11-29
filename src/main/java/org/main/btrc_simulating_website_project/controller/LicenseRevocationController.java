package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-7 Goal-4: License Revocation. */
public class LicenseRevocationController extends GoalWorkspaceController {
    private final LicenseOversightService service = new LicenseOversightService(Session.getLicensingOfficer());

    @Override protected String getTitle() { return "Goal-4: License Revocation"; }
    @Override protected String getDescription() {
        return "Permanently revoke a license that is Suspended or belongs to a repeat offender. "
                + "Open change requests for the license are rejected automatically.";
    }
    @Override protected boolean isLicensingGoal() { return true; }
    @Override protected List<String> getColumns() {
        return List.of("License No", "Holder", "Category", "Status", "Repeat Offender", "Can Be Revoked");
    }
    @Override protected List<String> getFilters() { return List.of("All", "Suspended", "Active"); }
    @Override protected String getFilterLabel() { return "Status"; }

    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (LicenseRegistryRecord l : service.searchLicenses(keyword, filter)) {
            boolean repeat = service.complianceCounts(l.getOperatorId())[1] > 0;
            rows.add(new GoalRow(l, l.getLicenseNumber(), Stores.operatorName(l.getOperatorId()), l.getCategory(),
                    l.getStatus(), repeat ? "Yes" : "No", service.revocationProblem(l) == null ? "Yes" : "No"));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) {
        LicenseRegistryRecord l = row.as();
        String problem = service.revocationProblem(l);
        return service.describeLicense(l) + "\nRevocation: " + (problem == null ? "allowed" : "not possible - " + problem);
    }
    @Override protected List<String> getDecisions(GoalRow row) {
        return service.revocationProblem(row.<LicenseRegistryRecord>as()) == null ? List.of("Revoke License") : List.of();
    }
    @Override protected String noActionMessage(GoalRow row) { return service.revocationProblem(row.<LicenseRegistryRecord>as()); }
    @Override protected String getReasonLabel() { return "Reason for revocation"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        return service.revoke(row.<LicenseRegistryRecord>as().getLicenseNumber(), reason);
    }
}
