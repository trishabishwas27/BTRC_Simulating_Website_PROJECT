package org.main.btrc_simulating_website_project.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import org.main.btrc_simulating_website_project.service.OperationResult;

import java.time.LocalDate;
import java.util.List;

/**
 * Common controller of the goal screens (User-7 Goals 3-8 and User-8 Goals 3-8).
 * All of them show a list, a details box and (optionally) an action form, so they share
 * goal-workspace-view.fxml. A subclass only describes its goal through the abstract methods.
 */
public abstract class GoalWorkspaceController {

    @FXML private Label titleLabel;
    @FXML private Label descriptionLabel;
    @FXML private TextField searchField;
    @FXML private Label filterLabel;
    @FXML private ComboBox<String> filterComboBox;
    @FXML private TableView<GoalRow> tableView;
    @FXML private Label summaryLabel;
    @FXML private TextArea detailsArea;
    @FXML private Button takeActionButton;
    @FXML private Button exportButton;
    @FXML private TitledPane actionPane;
    @FXML private ComboBox<String> decisionComboBox;
    @FXML private Label dateLabel;
    @FXML private DatePicker datePicker;
    @FXML private Label reasonLabel;
    @FXML private TextArea reasonArea;
    @FXML private Label errorLabel;
    @FXML private Label resultLabel;

    private GoalRow actionRow;

    // ------------------------------------------------ what a goal has to describe

    protected abstract String getTitle();
    protected abstract String getDescription();
    protected abstract List<String> getColumns();
    protected abstract List<GoalRow> loadRows(String keyword, String filter);
    protected abstract String describe(GoalRow row);
    /** true = the goal belongs to the Licensing Officer (for the Back button). */
    protected abstract boolean isLicensingGoal();

    protected List<String> getFilters() { return List.of(); }
    protected String getFilterLabel() { return "Filter"; }
    /** Decisions the user can take for the row. Empty list = no action possible. */
    protected List<String> getDecisions(GoalRow row) { return List.of(); }
    protected String noActionMessage(GoalRow row) { return "No action is available for the selected record."; }
    /** Label of the date field for the decision, or null when no date is needed. */
    protected String getDateLabel(String decision) { return null; }
    protected int getMinReasonLength(String decision) { return 10; }
    protected String getReasonLabel() { return "Reason / note"; }
    protected OperationResult perform(GoalRow row, String decision, String reason, LocalDate date) {
        return OperationResult.fail("No action defined.");
    }
    /** Called when the user presses Search (for example to write an audit entry). */
    protected void onSearched(String keyword, String filter) { }
    protected boolean isExportable() { return false; }
    protected OperationResult export(String filter) { return OperationResult.fail("Export is not available."); }
    protected boolean hasSearchText() { return true; }

    // ------------------------------------------------ view logic

    @FXML
    public void initialize() {
        titleLabel.setText(getTitle());
        descriptionLabel.setText(getDescription());
        reasonLabel.setText(getReasonLabel());

        List<String> columns = getColumns();
        for (int i = 0; i < columns.size(); i++) {
            final int index = i;
            TableColumn<GoalRow, String> column = new TableColumn<>(columns.get(i));
            column.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCell(index)));
            tableView.getColumns().add(column);
        }
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        boolean filtered = !getFilters().isEmpty();
        filterLabel.setText(getFilterLabel());
        filterLabel.setVisible(filtered);
        filterLabel.setManaged(filtered);
        filterComboBox.setVisible(filtered);
        filterComboBox.setManaged(filtered);
        filterComboBox.getItems().setAll(getFilters());
        if (filtered) {
            filterComboBox.setValue(getFilters().get(0));
        }
        searchField.setVisible(hasSearchText());
        searchField.setManaged(hasSearchText());

        boolean exportable = isExportable();
        exportButton.setVisible(exportable);
        exportButton.setManaged(exportable);

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldRow, newRow) -> {
            detailsArea.setText(newRow == null ? "" : describe(newRow));
            hideActionPane();
        });
        decisionComboBox.valueProperty().addListener((obs, oldValue, newValue) -> updateDecisionFields());
        hideActionPane();
        refresh();
    }

    private void refresh() {
        String filter = filterComboBox.getValue();
        List<GoalRow> rows = loadRows(searchField.getText(), filter);
        tableView.getItems().setAll(rows);
        detailsArea.clear();
        summaryLabel.setText(rows.size() + " row(s)");
        takeActionButton.setVisible(true);
    }

    @FXML
    protected void onSearch() {
        onSearched(searchField.getText(), filterComboBox.getValue());
        hideActionPane();
        resultLabel.setText("");
        refresh();
    }

    @FXML
    protected void onClear() {
        searchField.clear();
        if (!getFilters().isEmpty()) {
            filterComboBox.setValue(getFilters().get(0));
        }
        onSearch();
    }

    @FXML
    protected void onTakeAction() {
        GoalRow row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) {
            AlertHelper.warning("Nothing selected", "Select a row in the table first.");
            return;
        }
        List<String> decisions = getDecisions(row);
        if (decisions.isEmpty()) {
            AlertHelper.warning("No action possible", noActionMessage(row));
            return;
        }
        actionRow = row;
        decisionComboBox.getItems().setAll(decisions);
        decisionComboBox.setValue(decisions.size() == 1 ? decisions.get(0) : null);
        reasonArea.clear();
        datePicker.setValue(null);
        errorLabel.setText("");
        resultLabel.setText("");
        actionPane.setVisible(true);
        actionPane.setManaged(true);
        actionPane.setExpanded(true);
        updateDecisionFields();
    }

    @FXML
    protected void onSubmit() {
        String decision = decisionComboBox.getValue();
        String reason = reasonArea.getText() == null ? "" : reasonArea.getText().trim();
        if (decision == null) {
            errorLabel.setText("Select a decision.");
            return;
        }
        if (reason.length() < getMinReasonLength(decision)) {
            errorLabel.setText(getReasonLabel() + " must have at least " + getMinReasonLength(decision) + " characters ("
                    + reason.length() + " entered).");
            return;
        }
        if (getDateLabel(decision) != null && datePicker.getValue() == null) {
            errorLabel.setText(getDateLabel(decision) + " is required.");
            return;
        }
        errorLabel.setText("");
        if (!AlertHelper.confirm("Confirm", "Do you want to submit \"" + decision + "\"?")) {
            return;
        }
        OperationResult result = perform(actionRow, decision, reason, datePicker.getValue());
        if (!result.isSuccess()) {
            AlertHelper.warning("Action not completed", result.getMessage());
            return;
        }
        AlertHelper.info("Done", result.getMessage());
        hideActionPane();
        refresh();
        resultLabel.setText(result.getMessage());
    }

    @FXML
    protected void onCancel() {
        if (reasonArea.getText().isBlank() || AlertHelper.confirm("Cancel", "Discard the unsaved input?")) {
            hideActionPane();
        }
    }

    @FXML
    protected void onExport() {
        OperationResult result = export(filterComboBox.getValue());
        if (result.isSuccess()) {
            AlertHelper.info("Report saved", result.getMessage());
            resultLabel.setText(result.getMessage());
        } else {
            AlertHelper.error("Export failed", result.getMessage());
        }
    }

    @FXML
    protected void onBack() {
        if (isLicensingGoal()) {
            ViewNavigator.<LicensingDashboardController>show("licensing-dashboard-view.fxml", "Licensing Dashboard");
        } else {
            ViewNavigator.<DivisionDashboardController>show("division-dashboard-view.fxml", "Division Head Dashboard");
        }
    }

    private void hideActionPane() {
        actionPane.setVisible(false);
        actionPane.setManaged(false);
        actionRow = null;
    }

    private void updateDecisionFields() {
        String decision = decisionComboBox.getValue();
        String label = decision == null ? null : getDateLabel(decision);
        dateLabel.setText(label == null ? "" : label);
        dateLabel.setVisible(label != null);
        dateLabel.setManaged(label != null);
        datePicker.setVisible(label != null);
        datePicker.setManaged(label != null);
    }
}
