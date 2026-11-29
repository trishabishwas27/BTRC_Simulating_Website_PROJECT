package org.main.btrc_simulating_website_project.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TitledPane;
import org.main.btrc_simulating_website_project.model.ComplaintCase;
import org.main.btrc_simulating_website_project.model.ComplaintReviewDecision;
import org.main.btrc_simulating_website_project.model.ComplaintReviewRecord;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;
import org.main.btrc_simulating_website_project.service.DivisionReviewService;
import org.main.btrc_simulating_website_project.service.OperationResult;
import org.main.btrc_simulating_website_project.service.Session;
import org.main.btrc_simulating_website_project.service.Stores;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** User-8 Goal-1: Complaint Case Review. */
public class ComplaintCaseController {

    @FXML private Label titleLabel;
    @FXML private Label statusLabel;
    @FXML private Label ticketLabel;
    @FXML private Label citizenLabel;
    @FXML private Label categoryLabel;
    @FXML private Label operatorLabel;
    @FXML private Label priorityLabel;
    @FXML private Label dateLabel;
    @FXML private TextArea descriptionArea;
    @FXML private TextArea findingsArea;
    @FXML private TextArea evidenceArea;
    @FXML private ListView<String> attachmentsListView;
    @FXML private ListView<String> communicationListView;
    @FXML private ListView<String> reviewsListView;

    @FXML private TableView<StatusHistoryEntry> historyTableView;
    @FXML private TableColumn<StatusHistoryEntry, String> histWhenColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histFromColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histToColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histByColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histNoteColumn;

    @FXML private Button reviewCaseButton;
    @FXML private TitledPane reviewPane;
    @FXML private ComboBox<ComplaintReviewDecision> decisionComboBox;
    @FXML private Label decisionErrorLabel;
    @FXML private TextArea commentsArea;
    @FXML private Label commentsErrorLabel;
    @FXML private TextArea actionArea;
    @FXML private Label actionErrorLabel;
    @FXML private Label resultLabel;

    private DivisionReviewService service;
    private ComplaintCase complaint;
    private int loadedVersion;
    private boolean reviewing;
    private boolean submitAttempted;
    private final Set<String> touchedFields = new HashSet<>();

    @FXML
    public void initialize() {
        service = new DivisionReviewService(Session.getDivisionHead());

        histWhenColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.dateTime(c.getValue().getChangedAt())));
        histFromColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getOldStatus()));
        histToColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNewStatus()));
        histByColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getChangedBy()));
        histNoteColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.text(c.getValue().getNote())));

        decisionComboBox.getItems().addAll(ComplaintReviewDecision.values());

        // real-time validation: a field is checked as soon as the Division Head edits it
        decisionComboBox.valueProperty().addListener((obs, o, n) -> liveValidate(DivisionReviewService.FIELD_DECISION));
        commentsArea.textProperty().addListener((obs, o, n) -> liveValidate(DivisionReviewService.FIELD_COMMENTS));
        actionArea.textProperty().addListener((obs, o, n) -> liveValidate(DivisionReviewService.FIELD_ACTION));
        hideReviewForm();
    }

    /** Event-4: load the case detail view. */
    public void loadCase(String ticketId) {
        complaint = service.findComplaint(ticketId);
        if (complaint == null) {
            AlertHelper.error("Case not found", "Case " + ticketId + " does not exist.");
            return;
        }
        loadedVersion = complaint.getVersion();
        reviewing = false;
        titleLabel.setText("Complaint Case " + complaint.getTicketId());
        statusLabel.setText("Status: " + complaint.getStatus());
        ticketLabel.setText(complaint.getTicketId());
        citizenLabel.setText(complaint.getCitizenName());
        categoryLabel.setText(complaint.getCategory());
        operatorLabel.setText(Stores.operatorName(complaint.getOperatorId()));
        priorityLabel.setText(complaint.getPriority());
        dateLabel.setText(Formats.date(complaint.getDateFiled()));
        descriptionArea.setText(complaint.getDescription());
        findingsArea.setText(Formats.text(complaint.getInvestigationFindings()));
        evidenceArea.setText(Formats.text(complaint.getEvidence()));
        attachmentsListView.getItems().setAll(complaint.getAttachments());
        communicationListView.getItems().setAll(complaint.getCommunicationHistory());
        historyTableView.getItems().setAll(service.getHistory(ticketId));

        reviewsListView.getItems().clear();
        for (ComplaintReviewRecord r : service.getComplaintReviews(ticketId)) {
            reviewsListView.getItems().add(Formats.dateTime(r.getReviewedAt()) + "  |  " + r.getDecision()
                    + "  |  " + r.getComments() + "  |  Action: " + Formats.text(r.getRequiredAction()));
        }
        hideReviewForm();
        reviewCaseButton.setDisable(false);
    }

    /** Event-5 to Event-7: verify the case can be reviewed, then show the review form. */
    @FXML
    private void onReviewCase() {
        OperationResult check = service.beginComplaintReview(complaint.getTicketId());
        if (!check.isSuccess()) {
            AlertHelper.warning("Case cannot be reviewed", check.getMessage()
                    + "\n\nRouting: the case stays with its current queue (" + complaint.getStatus() + ").");
            return;
        }
        reviewing = true;
        submitAttempted = false;
        touchedFields.clear();
        decisionComboBox.setValue(null);
        commentsArea.clear();
        actionArea.clear();
        clearErrors();
        reviewPane.setVisible(true);
        reviewPane.setManaged(true);
        reviewPane.setExpanded(true);
        reviewCaseButton.setDisable(true);
        resultLabel.setText("");
    }

    /** Event-10: Cancel with a confirmation dialog. */
    @FXML
    private void onCancelReview() {
        if (!AlertHelper.confirm("Cancel review", "Discard the unsaved input and return to the case view?")) {
            return;
        }
        service.releaseComplaint(complaint.getTicketId());
        loadCase(complaint.getTicketId());
    }

    /** Event-11 to Event-15: submit the review. */
    @FXML
    private void onSubmitReview() {
        submitAttempted = true;
        if (!showValidationErrors()) {
            return;
        }
        OperationResult result = service.submitComplaintReview(complaint.getTicketId(), loadedVersion,
                decisionComboBox.getValue(), commentsArea.getText(), actionArea.getText());
        if (!result.isSuccess()) {
            AlertHelper.warning("Review not saved", result.getMessage());
            loadCase(complaint.getTicketId());
            return;
        }
        String ticket = complaint.getTicketId();
        loadCase(ticket);
        resultLabel.setText("SUCCESS: " + result.getMessage());
        AlertHelper.info("Review submitted", result.getMessage());
    }

    @FXML
    private void onBackToDashboard() {
        if (reviewing && complaint != null) {
            service.releaseComplaint(complaint.getTicketId());
        }
        ViewNavigator.<DivisionDashboardController>show("division-dashboard-view.fxml", "Division Head Dashboard");
    }

    // ------------------------------------------------------------ validation helpers

    private void liveValidate(String field) {
        if (!reviewing) {
            return;
        }
        touchedFields.add(field);
        showValidationErrors();
    }

    /** Shows inline errors next to the offending fields. Returns true when the form is valid. */
    private boolean showValidationErrors() {
        Map<String, String> errors = service.validateComplaintReview(decisionComboBox.getValue(),
                commentsArea.getText(), actionArea.getText());
        setError(decisionErrorLabel, errors.get(DivisionReviewService.FIELD_DECISION), DivisionReviewService.FIELD_DECISION);
        setError(commentsErrorLabel, errors.get(DivisionReviewService.FIELD_COMMENTS), DivisionReviewService.FIELD_COMMENTS);
        setError(actionErrorLabel, errors.get(DivisionReviewService.FIELD_ACTION), DivisionReviewService.FIELD_ACTION);
        return errors.isEmpty();
    }

    private void setError(Label label, String message, String field) {
        boolean show = message != null && (submitAttempted || touchedFields.contains(field));
        label.setText(show ? message : "");
    }

    private void clearErrors() {
        decisionErrorLabel.setText("");
        commentsErrorLabel.setText("");
        actionErrorLabel.setText("");
    }

    private void hideReviewForm() {
        reviewPane.setVisible(false);
        reviewPane.setManaged(false);
        clearErrors();
        resultLabel.setText("");
    }
}
