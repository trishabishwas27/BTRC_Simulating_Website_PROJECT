package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-7 Goal-6: License Expiry Monitoring. */
public class ExpiryMonitoringController extends GoalWorkspaceController {
    private final LicenseOversightService service = new LicenseOversightService(Session.getLicensingOfficer());

    @Override protected String getTitle() { return "Goal-6: License Expiry Monitoring"; }
    @Override protected String getDescription() {
        return "List licenses that are close to expiry or already expired. Send a renewal reminder to the operator "
                + "or mark an Active license whose expiry date has passed as Expired.";
    }
    @Override protected boolean isLicensingGoal() { return true; }
    @Override protected boolean hasSearchText() { return false; }
    @Override protected List<String> getColumns() {
        return List.of("License No", "Holder", "Category", "Expiry", "Days Left", "Status");
    }
    @Override protected List<String> getFilters() { return LicenseOversightService.EXPIRY_FILTERS; }
    @Override protected String getFilterLabel() { return "Expiry"; }

    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (LicenseRegistryRecord l : service.expiringLicenses(filter)) {
            long days = ChronoUnit.DAYS.between(LocalDate.now(), l.getExpiryDate());
            rows.add(new GoalRow(l, l.getLicenseNumber(), Stores.operatorName(l.getOperatorId()), l.getCategory(),
                    l.getExpiryDate().toString(), String.valueOf(days), l.getStatus()));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) { return service.describeLicense(row.<LicenseRegistryRecord>as()); }
    @Override protected List<String> getDecisions(GoalRow row) {
        LicenseRegistryRecord l = row.as();
        List<String> decisions = new ArrayList<>(List.of("Send Renewal Reminder"));
        if (l.isActive() && l.getExpiryDate().isBefore(LocalDate.now())) decisions.add("Mark as Expired");
        return decisions;
    }
    @Override protected int getMinReasonLength(String decision) { return 0; }
    @Override protected String getReasonLabel() { return "Note (optional)"; }
    @Override protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        String number = row.<LicenseRegistryRecord>as().getLicenseNumber();
        return decision.startsWith("Send") ? service.sendRenewalReminder(number) : service.markExpired(number);
    }
}
