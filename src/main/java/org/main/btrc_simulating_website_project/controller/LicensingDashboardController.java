package org.main.btrc_simulating_website_project.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.main.btrc_simulating_website_project.model.ApplicationStatus;
import org.main.btrc_simulating_website_project.model.LicenseApplication;
import org.main.btrc_simulating_website_project.model.LicenseRegistryRecord;
import org.main.btrc_simulating_website_project.model.LicensingOfficer;
import org.main.btrc_simulating_website_project.model.RequestType;
import org.main.btrc_simulating_website_project.service.LicensingService;
import org.main.btrc_simulating_website_project.service.Session;
import org.main.btrc_simulating_website_project.service.StorageException;
import org.main.btrc_simulating_website_project.service.Stores;

/** Licensing Dashboard of the Licensing Officer (User-7): the licensing queue with search/filter. */
public class LicensingDashboardController {

    @FXML private Label officerLabel;
    @FXML private Label summaryLabel;
    @FXML private ComboBox<RequestType> typeComboBox;
    @FXML private ComboBox<ApplicationStatus> statusComboBox;
    @FXML private TextField searchTextField;

    @FXML private TableView<LicenseApplication> requestTableView;
    @FXML private TableColumn<LicenseApplication, String> requestIdColumn;
    @FXML private TableColumn<LicenseApplication, String> operatorColumn;
    @FXML private TableColumn<LicenseApplication, String> typeColumn;
    @FXML private TableColumn<LicenseApplication, String> categoryColumn;
    @FXML private TableColumn<LicenseApplication, String> dateColumn;
    @FXML private TableColumn<LicenseApplication, String> statusColumn;
    @FXML private TableColumn<LicenseApplication, String> daysColumn;

    private LicensingService service;

    @FXML
    public void initialize() {
        LicensingOfficer officer = Session.getLicensingOfficer();
        service = new LicensingService(officer);
        officerLabel.setText(officer.getFullName() + "  |  " + officer.getRoleName());

        requestIdColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRequestId()));
        operatorColumn.setCellValueFactory(c -> new SimpleStringProperty(Stores.operatorName(c.getValue().getOperatorId())));
        typeColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRequestType().getLabel()));
        categoryColumn.setCellValueFactory(c -> new SimpleStringProperty(categoryOf(c.getValue())));
        dateColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.date(c.getValue().getDateSubmitted())));
        statusColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus().getLabel()));
        daysColumn.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getStatus().isFinal() ? "-" : String.valueOf(c.getValue().getDaysPending())));

        typeComboBox.getItems().addAll(RequestType.values());
        statusComboBox.getItems().addAll(ApplicationStatus.values());
        refreshTable();
    }

    /** New applications show the proposed category; change requests show the category of the linked license. */
    private String categoryOf(LicenseApplication app) {
        if (app.getProposedCategory() != null) {
            return app.getProposedCategory();
        }
        LicenseRegistryRecord license = service.findLicense(app.getLinkedLicenseNumber());
        return license == null ? "-" : license.getCategory();
    }

    private void refreshTable() {
        try {
            requestTableView.getItems().setAll(service.search(typeComboBox.getValue(), statusComboBox.getValue(),
                    searchTextField.getText()));
            summaryLabel.setText(requestTableView.getItems().size() + " request(s) shown");
        } catch (StorageException e) {
            AlertHelper.error("Data error", e.getMessage());
        }
    }

    @FXML
    private void onSearch() {
        refreshTable();
    }

    @FXML
    private void onClearFilters() {
        typeComboBox.setValue(null);
        statusComboBox.setValue(null);
        searchTextField.clear();
        refreshTable();
    }

    @FXML
    private void onOpenApplication() {
        LicenseApplication selected = requestTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertHelper.warning("Nothing selected", "Select a New Application from the table first.");
            return;
        }
        if (selected.getRequestType() != RequestType.NEW_APPLICATION) {
            AlertHelper.warning("Wrong request type", selected.getRequestId() + " is a "
                    + selected.getRequestType() + " request. Use \"Open Request\" for it.");
            return;
        }
        ApplicationReviewController controller = ViewNavigator.show("application-review-view.fxml",
                "Review License Application");
        if (controller != null) {
            controller.loadRequest(selected.getRequestId());
        }
    }

    @FXML
    private void onOpenRequest() {
        LicenseApplication selected = requestTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertHelper.warning("Nothing selected", "Select a Renewal, Transfer or Amendment request first.");
            return;
        }
        if (selected.getRequestType() == RequestType.NEW_APPLICATION) {
            AlertHelper.warning("Wrong request type", selected.getRequestId()
                    + " is a New Application. Use \"Open Application\" for it.");
            return;
        }
        RequestReviewController controller = ViewNavigator.show("request-review-view.fxml",
                "License Renewal Processing");
        if (controller != null) {
            controller.loadRequest(selected.getRequestId());
        }
    }

    @FXML
    private void onSwitchToDivisionHead() {
        ViewNavigator.<DivisionDashboardController>show("division-dashboard-view.fxml", "Division Head Dashboard");
    }

    @FXML private void onGoal3() { ViewNavigator.showWith("goal-workspace-view.fxml", "License Suspension", new LicenseSuspensionController()); }
    @FXML private void onGoal4() { ViewNavigator.showWith("goal-workspace-view.fxml", "License Revocation", new LicenseRevocationController()); }
    @FXML private void onGoal5() { ViewNavigator.showWith("goal-workspace-view.fxml", "License Registry Inquiry", new LicenseInquiryController()); }
    @FXML private void onGoal6() { ViewNavigator.showWith("goal-workspace-view.fxml", "License Expiry Monitoring", new ExpiryMonitoringController()); }
    @FXML private void onGoal7() { ViewNavigator.showWith("goal-workspace-view.fxml", "Information Request Follow-up", new InformationFollowUpController()); }
    @FXML private void onGoal8() { ViewNavigator.showWith("goal-workspace-view.fxml", "Licensing Activity Report", new LicensingReportController()); }
}
