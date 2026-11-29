package org.main.btrc_simulating_website_project.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import org.main.btrc_simulating_website_project.model.ApplicationStatus;
import org.main.btrc_simulating_website_project.model.BackgroundRecord;
import org.main.btrc_simulating_website_project.model.LicenseHistoryEntry;
import org.main.btrc_simulating_website_project.model.LicenseRegistryRecord;
import org.main.btrc_simulating_website_project.model.RequestType;
import org.main.btrc_simulating_website_project.service.OperationResult;
import org.main.btrc_simulating_website_project.service.Stores;

/** User-7 Goal-2: License Renewal Processing (Renewal, Transfer or Amendment of an existing license). */
public class RequestReviewController extends LicenseReviewController {

    @FXML private Label changeCurrentTitleLabel;
    @FXML private Label changeCurrentLabel;
    @FXML private Label changeProposedTitleLabel;
    @FXML private Label changeProposedLabel;

    @FXML private Label licenseNumberLabel;
    @FXML private Label licenseHolderLabel;
    @FXML private Label licenseCategoryLabel;
    @FXML private Label licenseIssueLabel;
    @FXML private Label licenseExpiryLabel;
    @FXML private Label licenseStatusLabel;
    @FXML private Label licenseAddressLabel;
    @FXML private Label licensePhoneLabel;

    @FXML private TableView<LicenseHistoryEntry> licenseHistoryTableView;
    @FXML private TableColumn<LicenseHistoryEntry, String> lhDateColumn;
    @FXML private TableColumn<LicenseHistoryEntry, String> lhTypeColumn;
    @FXML private TableColumn<LicenseHistoryEntry, String> lhFieldColumn;
    @FXML private TableColumn<LicenseHistoryEntry, String> lhOldColumn;
    @FXML private TableColumn<LicenseHistoryEntry, String> lhNewColumn;

    @FXML private TextArea complianceArea;
    @FXML private Label transfereeBackgroundLabel;
    @FXML private Button applyChangeButton;

    @Override
    protected void setupSpecific() {
        lhDateColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.date(c.getValue().getChangeDate())));
        lhTypeColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getChangeType()));
        lhFieldColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFieldName()));
        lhOldColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getOldValue()));
        lhNewColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNewValue()));
        applyChangeButton.setVisible(false);
        applyChangeButton.setManaged(false);
    }

    @Override
    protected String getSelectedCategory() {
        return null;   // a change request does not select a new category
    }

    @Override
    protected void showSpecificDetails(boolean assignedToMe) {
        LicenseRegistryRecord license = service.findLicense(application.getLinkedLicenseNumber());
        showLicense(license);
        showRequestedChange(license);

        boolean reviewStarted = application.getStatus() != ApplicationStatus.SUBMITTED
                && application.getStatus() != ApplicationStatus.INFO_PROVIDED;
        complianceArea.setText(reviewStarted
                ? service.getComplianceStanding(application).describe()
                : "Click \"Start Review\" to load the Compliance Standing (U3-3, U3-7, U9-5, U12-1).");

        if (application.getRequestType() == RequestType.TRANSFER) {
            BackgroundRecord background = service.getBackground(application.getTransfereeId());
            transfereeBackgroundLabel.setText(background == null
                    ? "No background record (U4-10) for the transferee."
                    : (background.isComplete() ? "COMPLETE" : "INCOMPLETE") + " - " + background.getSummary());
        } else {
            transfereeBackgroundLabel.setText("Not required for a " + application.getRequestType() + " request.");
        }

        boolean approved = application.getStatus() == ApplicationStatus.APPROVED;
        applyChangeButton.setVisible(approved);
        applyChangeButton.setManaged(approved);
        if (application.getStatus() == ApplicationStatus.COMPLETED) {
            resultLabel.setText("The approved change has been applied to the license.");
        }
    }

    private void showLicense(LicenseRegistryRecord license) {
        if (license == null) {
            licenseNumberLabel.setText(Formats.text(application.getLinkedLicenseNumber()) + " (not found in U4-4)");
            licenseHolderLabel.setText("-");
            licenseCategoryLabel.setText("-");
            licenseIssueLabel.setText("-");
            licenseExpiryLabel.setText("-");
            licenseStatusLabel.setText("-");
            licenseAddressLabel.setText("-");
            licensePhoneLabel.setText("-");
            licenseHistoryTableView.getItems().clear();
            return;
        }
        licenseNumberLabel.setText(license.getLicenseNumber());
        licenseHolderLabel.setText(Stores.operatorName(license.getOperatorId()));
        licenseCategoryLabel.setText(license.getCategory());
        licenseIssueLabel.setText(Formats.date(license.getIssueDate()));
        licenseExpiryLabel.setText(Formats.date(license.getExpiryDate()));
        licenseStatusLabel.setText(license.getStatus()
                + (service.isWithinChangeWindow(license) ? "" : "  (outside grace period)"));
        licenseAddressLabel.setText(Formats.text(license.getBusinessAddress()));
        licensePhoneLabel.setText(Formats.text(license.getContactPhone()));
        licenseHistoryTableView.getItems().setAll(license.getHistory());
    }

    /** Renewal shows current/proposed expiry, Transfer transferor/transferee, Amendment current/proposed values. */
    private void showRequestedChange(LicenseRegistryRecord license) {
        switch (application.getRequestType()) {
            case RENEWAL -> {
                changeCurrentTitleLabel.setText("Current expiry");
                changeCurrentLabel.setText(license == null ? "-" : Formats.date(license.getExpiryDate()));
                changeProposedTitleLabel.setText("Proposed expiry");
                changeProposedLabel.setText(Formats.date(application.getProposedExpiry()));
            }
            case TRANSFER -> {
                changeCurrentTitleLabel.setText("Transferor");
                changeCurrentLabel.setText(Stores.operatorName(application.getOperatorId()));
                changeProposedTitleLabel.setText("Transferee");
                changeProposedLabel.setText(Stores.operatorName(application.getTransfereeId()));
            }
            default -> {
                changeCurrentTitleLabel.setText("Current " + Formats.text(application.getAmendmentField()));
                changeCurrentLabel.setText(Formats.text(application.getCurrentValue()));
                changeProposedTitleLabel.setText("Proposed " + Formats.text(application.getAmendmentField()));
                changeProposedLabel.setText(Formats.text(application.getProposedValue()));
            }
        }
    }

    @FXML
    private void onApplyChange() {
        if (!AlertHelper.confirm("Apply approved change",
                "Apply the approved " + application.getRequestType() + " to license "
                        + application.getLinkedLicenseNumber() + "? The old information will be kept in the license history.")) {
            return;
        }
        OperationResult result = service.applyApprovedChange(application.getRequestId(), loadedVersion);
        if (!result.isSuccess()) {
            AlertHelper.warning("Change not applied", result.getMessage());
            loadRequest(application.getRequestId());
            return;
        }
        AlertHelper.info("Change applied", result.getMessage());
        loadRequest(application.getRequestId());
        resultLabel.setText(result.getMessage());
    }
}
