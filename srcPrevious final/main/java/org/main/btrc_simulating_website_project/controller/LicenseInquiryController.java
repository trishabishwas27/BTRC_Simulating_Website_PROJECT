package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-7 Goal-5: License Registry Inquiry (read-only search with license history). */
public class LicenseInquiryController extends GoalWorkspaceController {
    private final LicenseOversightService service = new LicenseOversightService(Session.getLicensingOfficer());

    @Override protected String getTitle() { return "Goal-5: License Registry Inquiry"; }
    @Override protected String getDescription() {
        return "Search the license registry by license number, operator or category and read the full license record and history. "
                + "Every search is written to the audit log.";
    }
    @Override protected boolean isLicensingGoal() { return true; }
    @Override protected List<String> getColumns() {
        return List.of("License No", "Holder", "Category", "Issued", "Expiry", "Status");
    }
    @Override protected List<String> getFilters() { return List.of("All", "Active", "Expired", "Suspended", "Revoked"); }
    @Override protected String getFilterLabel() { return "Status"; }
    @Override protected void onSearched(String keyword, String filter) { service.logInquiry(keyword, filter); }

    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (LicenseRegistryRecord l : service.searchLicenses(keyword, filter)) {
            rows.add(new GoalRow(l, l.getLicenseNumber(), Stores.operatorName(l.getOperatorId()), l.getCategory(),
                    l.getIssueDate().toString(), l.getExpiryDate().toString(), l.getStatus()));
        }
        return rows;
    }
    @Override protected String describe(GoalRow row) { return service.describeLicense(row.<LicenseRegistryRecord>as()); }
}
