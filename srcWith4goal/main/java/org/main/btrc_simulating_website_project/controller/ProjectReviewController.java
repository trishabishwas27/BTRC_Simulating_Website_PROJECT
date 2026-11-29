package org.main.btrc_simulating_website_project.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TitledPane;
import org.main.btrc_simulating_website_project.model.Project;
import org.main.btrc_simulating_website_project.model.ProjectReviewDecision;
import org.main.btrc_simulating_website_project.model.ProjectReviewRecord;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;
import org.main.btrc_simulating_website_project.service.DivisionReviewService;
import org.main.btrc_simulating_website_project.service.OperationResult;
import org.main.btrc_simulating_website_project.service.Session;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** User-8 Goal-2: Project Review. */
public class ProjectReviewController {

    @FXML private Label titleLabel;
    @FXML private Label statusLabel;
    @FXML private Label projectIdLabel;
    @FXML private Label projectTitleLabel;
    @FXML private Label divisionLabel;
    @FXML private Label datesLabel;
    @FXML private Label progressLabel;
    @FXML private ProgressBar progressBar;
    @FXML private TextArea descriptionArea;
    @FXML private ListView<String> documentsListView;
    @FXML private ListView<String> reviewsListView;

    @FXML private TableView<StatusHistoryEntry> historyTableView;
    @FXML private TableColumn<StatusHistoryEntry, String> histWhenColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histFromColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histToColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histByColumn;
    @FXML private TableColumn<StatusHistoryEntry, String> histNoteColumn;

    @FXML private Button reviewProjectButton;
    @FXML private TitledPane reviewPane;
    @FXML private ComboBox<ProjectReviewDecision> decisionComboBox;
    @FXML private Label decisionErrorLabel;
    @FXML private TextArea commentsArea;
    @FXML private Label commentsErrorLabel;
    @FXML private TextArea actionArea;
    @FXML private Label actionErrorLabel;
    @FXML private Label resultLabel;

    private DivisionReviewService service;
    private Project project;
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

        decisionComboBox.getItems().addAll(ProjectReviewDecision.values());
        decisionComboBox.valueProperty().addListener((obs, o, n) -> liveValidate(DivisionReviewService.FIELD_DECISION));
        commentsArea.textProperty().addListener((obs, o, n) -> liveValidate(DivisionReviewService.FIELD_COMMENTS));
        actionArea.textProperty().addListener((obs, o, n) -> liveValidate(DivisionReviewService.FIELD_ACTION));
        hideReviewForm();
    }

    /** Event-2: show project details, progress, documents and status history. */
    public void loadProject(String projectId) {
        project = service.findProject(projectId);
        if (project == null) {
            AlertHelper.error("Project not found", "Project " + projectId + " does not exist.");
            return;
        }
        loadedVersion = project.getVersion();
        reviewing = false;
        titleLabel.setText("Project " + project.getProjectId());
        statusLabel.setText("Status: " + project.getStatus());
        projectIdLabel.setText(project.getProjectId());
        projectTitleLabel.setText(project.getTitle());
        divisionLabel.setText(project.getDivisionName());
        datesLabel.setText(Formats.date(project.getStartDate()) + "  to  " + Formats.date(project.getEndDate()));
        progressLabel.setText(project.getProgressPercent() + "% complete");
        progressBar.setProgress(project.getProgressPercent() / 100.0);
        descriptionArea.setText(project.getDescription());
        documentsListView.getItems().setAll(project.getDocuments());
        historyTableView.getItems().setAll(service.getHistory(projectId));

        reviewsListView.getItems().clear();
        for (ProjectReviewRecord r : service.getProjectReviews(projectId)) {
            reviewsListView.getItems().add(Formats.dateTime(r.getReviewedAt()) + "  |  " + r.getDecision()
                    + "  |  " + r.getComments() + "  |  Action: " + Formats.text(r.getRequiredAction()));
        }
        hideReviewForm();
        reviewProjectButton.setDisable(false);
    }

    /** Event-3/4: verify availability and open the review fields. */
    @FXML
    private void onReviewProject() {
        OperationResult check = service.checkProjectAvailable(project.getProjectId());
        if (!check.isSuccess()) {
            AlertHelper.warning("Project cannot be reviewed", check.getMessage());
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
        reviewProjectButton.setDisable(true);
        resultLabel.setText("");
    }

    @FXML
    private void onCancelReview() {
        if (!AlertHelper.confirm("Cancel review", "Discard the unsaved input and return to the project view?")) {
            return;
        }
        loadProject(project.getProjectId());
    }

    /** Event-5 to Event-8: final validation, confirmation, save and success message. */
    @FXML
    private void onSubmitReview() {
        submitAttempted = true;
        if (!showValidationErrors()) {
            return;
        }
        if (!AlertHelper.confirm("Confirm review", "Submit the review \"" + decisionComboBox.getValue()
                + "\" for project " + project.getProjectId() + "?")) {
            return;
        }
        OperationResult result = service.submitProjectReview(project.getProjectId(), loadedVersion,
                decisionComboBox.getValue(), commentsArea.getText(), actionArea.getText());
        if (!result.isSuccess()) {
            AlertHelper.warning("Review not saved", result.getMessage());
            loadProject(project.getProjectId());
            return;
        }
        String id = project.getProjectId();
        loadProject(id);
        resultLabel.setText("SUCCESS: " + result.getMessage());
        AlertHelper.info("Review submitted", result.getMessage());
    }

    @FXML
    private void onBackToDashboard() {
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

    private boolean showValidationErrors() {
        Map<String, String> errors = service.validateProjectReview(decisionComboBox.getValue(),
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
