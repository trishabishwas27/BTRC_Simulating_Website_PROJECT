package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-7 Goal-3: License Suspension and Reinstatement. */
public class LicenseSuspensionController extends GoalWorkspaceController {
    private final LicenseOversightService service = new LicenseOversightService(Session.getLicensingOfficer());

    @Override protected String getTitle() { return "Goal-3: License Suspension and Reinstatement"; }
    @Override protected String getDescription() {
        return "Suspend an Active license that has compliance problems (warnings, repeat-offender flag, open violations) "
                + "or reinstate a Suspended license once the problems are solved.";
    }
    @Override protected boolean isLicensingGoal() { return true; }
    @Override protected List<String> getColumns() {
        return List.of("License No", "Holder", "Category", "Expiry", "Status", "Warnings", "Open Violations");
    }
    @Override protected List<String> getFilters() { return List.of("All", "Active", "Suspended"); }
    @Override protected String getFilterLabel() { return "Status"; }

    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (LicenseRegistryRecord l : service.searchLicenses(keyword, filter)) {
            int[] c = service.complianceCounts(l.getOperatorId());
            rows.add(new GoalRow(l, l.getLicenseNumber(), Stores.operatorName(l.getOperatorId()), l.getCategory(),
                    l.getExpiryDate().toString(), l.getStatus(), String.valueOf(c[0]), String.valueOf(c[2])));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) { return service.describeLicense(row.<LicenseRegistryRecord>as()); }

    @Override protected List<String> getDecisions(GoalRow row) {
        LicenseRegistryRecord l = row.as();
        if (l.isActive()) return List.of("Suspend License");
        if (LicenseRegistryRecord.SUSPENDED.equals(l.getStatus())) return List.of("Reinstate License");
        return List.of();
    }
    @Override protected String noActionMessage(GoalRow row) {
        return "Only Active licenses can be suspended and only Suspended licenses can be reinstated.";
    }
    @Override protected String getDateLabel(String decision) { return decision.startsWith("Suspend") ? "Suspension review date *" : null; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        String number = row.<LicenseRegistryRecord>as().getLicenseNumber();
        return decision.startsWith("Suspend") ? service.suspend(number, reason, date) : service.reinstate(number, reason);
    }
}
