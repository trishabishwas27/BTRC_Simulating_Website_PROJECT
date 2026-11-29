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
import javafx.scene.control.TitledPane;
import org.main.btrc_simulating_website_project.model.ApplicationStatus;
import org.main.btrc_simulating_website_project.model.DecisionInput;
import org.main.btrc_simulating_website_project.model.DecisionType;
import org.main.btrc_simulating_website_project.model.FeeRecord;
import org.main.btrc_simulating_website_project.model.LicenseApplication;
import org.main.btrc_simulating_website_project.model.LicenseDocument;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;
import org.main.btrc_simulating_website_project.service.LicensingService;
import org.main.btrc_simulating_website_project.service.OperationResult;
import org.main.btrc_simulating_website_project.service.Session;
import org.main.btrc_simulating_website_project.service.Stores;

import java.util.List;

/**
 * Common behaviour of the two Licensing Officer review screens:
 * Goal-1 (New Application) and Goal-2 (Renewal / Transfer / Amendment).
 * Both views use the same fx:ids for the shared controls.
 */
public abstract class LicenseReviewController {

    // ---- shared controls
    @FXML protected Label titleLabel;
    @FXML protected Label statusLabel;
    @FXML protected Label requestIdLabel;
    @FXML protected Label requestTypeLabel;
    @FXML protected Label operatorLabel;
    @FXML protected Label submittedLabel;
    @FXML protected Label assignedLabel;
    @FXML protected Label feeLabel;
    @FXML protected Label resultLabel;
    @FXML protected Label missingLabel;

    @FXML protected TableView<LicenseDocument> documentTableView;
    @FXML protected TableColumn<LicenseDocument, String> docNameColumn;
    @FXML protected TableColumn<LicenseDocument, String> docMandatoryColumn;
    @FXML protected TableColumn<LicenseDocument, String> docStatusColumn;

    @FXML protected TableView<StatusHistoryEntry> historyTableView;
    @FXML protected TableColumn<StatusHistoryEntry, String> histWhenColumn;
    @FXML protected TableColumn<StatusHistoryEntry, String> histFromColumn;
    @FXML protected TableColumn<StatusHistoryEntry, String> histToColumn;
    @FXML protected TableColumn<StatusHistoryEntry, String> histByColumn;
    @FXML protected TableColumn<StatusHistoryEntry, String> histNoteColumn;

    @FXML protected Button startReviewButton;
    @FXML protected TextArea reviewNotesArea;
    @FXML protected Button recordDecisionButton;

    @FXML protected TitledPane decisionPane;
    @FXML protected ComboBox<DecisionType> decisionComboBox;
    @FXML protected ComboBox<String> reasonCodeComboBox;
    @FXML protected TextArea conditionsArea;
    @FXML protected TextArea requestedItemsArea;
    @FXML protected DatePicker deadlinePicker;
    @FXML protected Button submitDecisionButton;

    protected LicensingService service;
    protected LicenseApplication application;
    protected int loadedVersion;

    // ------------------------------------------------------------ hooks for subclasses

    /** Category chosen by the officer (only used by Goal-1; null for change requests). */
    protected abstract String getSelectedCategory();

    /** Fill the screen parts that are specific to the request type. */
    protected abstract void showSpecificDetails(boolean assignedToMe);

    /** Extra one-time setup of the subclass controls. */
    protected abstract void setupSpecific();

    // ------------------------------------------------------------ initialization

    @FXML
    public void initialize() {
        service = new LicensingService(Session.getLicensingOfficer());

        docNameColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDocumentName()));
        docMandatoryColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.yesNo(c.getValue().isMandatory())));
        docStatusColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getVerificationStatus()));

        histWhenColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.dateTime(c.getValue().getChangedAt())));
        histFromColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getOldStatus()));
        histToColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNewStatus()));
        histByColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getChangedBy()));
        histNoteColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.text(c.getValue().getNote())));

        reasonCodeComboBox.getItems().addAll(LicensingService.REASON_CODES);
        decisionComboBox.valueProperty().addListener((obs, oldValue, newValue) -> updateDecisionFields());

        hideDecisionPane();
        setupSpecific();
    }

    /** Called by the dashboard right after the view is loaded. */
    public void loadRequest(String requestId) {
        application = service.findRequest(requestId);
        if (application == null) {
            AlertHelper.error("Request not found", "Request " + requestId + " does not exist.");
            return;
        }
        loadedVersion = application.getVersion();
        boolean assignedToMe = application.getStatus() == ApplicationStatus.UNDER_REVIEW
                && Session.getLicensingOfficer().getUserId().equals(application.getAssignedOfficerId());

        titleLabel.setText("Request " + application.getRequestId() + " - " + application.getRequestType());
        statusLabel.setText("Status: " + application.getStatus());
        requestIdLabel.setText(application.getRequestId());
        requestTypeLabel.setText(application.getRequestType().getLabel());
        operatorLabel.setText(Stores.operatorName(application.getOperatorId()));
        submittedLabel.setText(Formats.date(application.getDateSubmitted()) + "  (" + application.getDaysPending()
                + " days pending)");
        assignedLabel.setText(application.getAssignedOfficerId() == null ? "Not assigned"
                : application.getAssignedOfficerId());

        documentTableView.getItems().setAll(service.getDocuments(application.getRequestId()));
        historyTableView.getItems().setAll(service.getHistory(application.getRequestId()));
        FeeRecord fee = service.getFee(application.getRequestId());
        feeLabel.setText(fee == null ? "No fee record (U12-1)" : (fee.isPaid() ? "PAID" : "NOT PAID")
                + "  -  amount BDT " + String.format("%,.0f", fee.getAmount())
                + (fee.getReceiptNo().isBlank() ? "" : "  -  receipt " + fee.getReceiptNo()));

        boolean startable = application.getStatus() == ApplicationStatus.SUBMITTED
                || application.getStatus() == ApplicationStatus.INFO_PROVIDED;
        startReviewButton.setDisable(!startable);
        reviewNotesArea.setDisable(!assignedToMe);
        recordDecisionButton.setDisable(!assignedToMe);
        hideDecisionPane();

        showSpecificDetails(assignedToMe);
    }

    // ------------------------------------------------------------ event handlers

    @FXML
    protected void onStartReview() {
        OperationResult result = service.startReview(application.getRequestId());
        if (!result.isSuccess()) {
            AlertHelper.warning("Review cannot start", result.getMessage());
            return;
        }
        loadRequest(application.getRequestId());
        resultLabel.setText(result.getMessage());
    }

    @FXML
    protected void onRecordDecision() {
        List<String> missing = service.findMissingRequirements(application, getSelectedCategory());
        decisionComboBox.getItems().clear();
        if (missing.isEmpty()) {
            decisionComboBox.getItems().addAll(DecisionType.values());
            missingLabel.setText("All requirements are met. You can forward the request for approval.");
            missingLabel.setStyle("-fx-text-fill: #1b7a2b;");
        } else {
            decisionComboBox.getItems().addAll(DecisionType.REQUEST_INFO, DecisionType.REJECT);
            missingLabel.setText("Missing requirements:\n - " + String.join("\n - ", missing));
            missingLabel.setStyle("-fx-text-fill: #b00020;");
            AlertHelper.warning("Requirements are missing",
                    "The request cannot be forwarded yet:\n - " + String.join("\n - ", missing)
                            + "\n\nYou can request additional information or reject the request.");
        }
        decisionComboBox.setValue(null);
        reasonCodeComboBox.setValue(null);
        conditionsArea.clear();
        requestedItemsArea.clear();
        deadlinePicker.setValue(null);
        updateDecisionFields();
        decisionPane.setVisible(true);
        decisionPane.setManaged(true);
        decisionPane.setExpanded(true);
    }

    @FXML
    protected void onCancelDecision() {
        hideDecisionPane();
    }

    @FXML
    protected void onSubmitDecision() {
        DecisionInput input = new DecisionInput(decisionComboBox.getValue(), getSelectedCategory(),
                reviewNotesArea.getText(), reasonCodeComboBox.getValue(), conditionsArea.getText(),
                requestedItemsArea.getText(), deadlinePicker.getValue());

        List<String> errors = service.validateDecision(application, input);
        if (!errors.isEmpty()) {
            AlertHelper.error("Incomplete decision", " - " + String.join("\n - ", errors));
            return;
        }
        OperationResult result = service.submitDecision(application.getRequestId(), loadedVersion, input);
        if (!result.isSuccess()) {
            AlertHelper.warning("Decision not saved", result.getMessage());
            loadRequest(application.getRequestId());
            return;
        }
        AlertHelper.info("Decision saved", result.getMessage());
        loadRequest(application.getRequestId());
        resultLabel.setText(result.getMessage());
    }

    @FXML
    protected void onBackToDashboard() {
        ViewNavigator.<LicensingDashboardController>show("licensing-dashboard-view.fxml", "Licensing Dashboard");
    }

    // ------------------------------------------------------------ helpers

    private void hideDecisionPane() {
        decisionPane.setVisible(false);
        decisionPane.setManaged(false);
    }

    /** Only the fields that belong to the chosen decision are enabled. */
    private void updateDecisionFields() {
        DecisionType type = decisionComboBox.getValue();
        reasonCodeComboBox.setDisable(type != DecisionType.REJECT);
        requestedItemsArea.setDisable(type != DecisionType.REQUEST_INFO);
        deadlinePicker.setDisable(type != DecisionType.REQUEST_INFO);
        conditionsArea.setDisable(type != DecisionType.FORWARD);
        submitDecisionButton.setDisable(type == null);
    }
}
