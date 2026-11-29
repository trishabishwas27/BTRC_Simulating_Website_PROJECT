package org.main.btrc_simulating_website_project.controller;

import org.main.btrc_simulating_website_project.model.*;
import org.main.btrc_simulating_website_project.service.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** User-8 Goal-8: Division Performance Report. */
public class DivisionReportController extends GoalWorkspaceController {
    private final DivisionOversightService service = new DivisionOversightService(Session.getDivisionHead());

    @Override protected String getTitle() { return "Goal-8: Division Performance Report"; }
    @Override protected String getDescription() {
        return "Summary of complaint outcomes, reviews and project status for a period. Export it as a text file in the reports folder.";
    }
    @Override protected boolean isLicensingGoal() { return false; }
    @Override protected boolean hasSearchText() { return false; }
    @Override protected List<String> getColumns() { return List.of("Section", "Item", "Count"); }
    @Override protected List<String> getFilters() { return DivisionOversightService.PERIODS; }
    @Override protected String getFilterLabel() { return "Period"; }
    @Override protected boolean isExportable() { return true; }
    @Override protected List<GoalRow> loadRows(String keyword, String filter) {
        List<GoalRow> rows = new ArrayList<>();
        for (String[] r : service.performanceReport(filter)) rows.add(new GoalRow(r, r));
        return rows;
    }
    @Override protected String describe(GoalRow row) { return row.getCell(0) + ": " + row.getCell(1) + " = " + row.getCell(2); }
    @Override protected OperationResult export(String period) { return service.exportReport(period, service.performanceReport(period)); }
}
