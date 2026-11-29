package org.main.btrc_simulating_website_project.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.main.btrc_simulating_website_project.model.ComplaintCase;
import org.main.btrc_simulating_website_project.model.DivisionHead;
import org.main.btrc_simulating_website_project.model.Project;
import org.main.btrc_simulating_website_project.service.DivisionReviewService;
import org.main.btrc_simulating_website_project.service.Session;
import org.main.btrc_simulating_website_project.service.StorageException;
import org.main.btrc_simulating_website_project.service.Stores;

/** Division Head Dashboard (User-8): complaint review queue and project review queue. */
public class DivisionDashboardController {

    @FXML private Label headLabel;

    // complaint queue
    @FXML private TextField complaintSearchField;
    @FXML private CheckBox complaintAllCheckBox;
    @FXML private Label complaintSummaryLabel;
    @FXML private TableView<ComplaintCase> complaintTableView;
    @FXML private TableColumn<ComplaintCase, String> ticketColumn;
    @FXML private TableColumn<ComplaintCase, String> citizenColumn;
    @FXML private TableColumn<ComplaintCase, String> complaintCategoryColumn;
    @FXML private TableColumn<ComplaintCase, String> complaintOperatorColumn;
    @FXML private TableColumn<ComplaintCase, String> complaintStatusColumn;
    @FXML private TableColumn<ComplaintCase, String> priorityColumn;
    @FXML private TableColumn<ComplaintCase, String> complaintDateColumn;

    // project queue
    @FXML private TextField projectSearchField;
    @FXML private CheckBox projectAllCheckBox;
    @FXML private Label projectSummaryLabel;
    @FXML private TableView<Project> projectTableView;
    @FXML private TableColumn<Project, String> projectIdColumn;
    @FXML private TableColumn<Project, String> projectTitleColumn;
    @FXML private TableColumn<Project, String> projectStatusColumn;
    @FXML private TableColumn<Project, String> progressColumn;
    @FXML private TableColumn<Project, String> endDateColumn;

    private DivisionReviewService service;

    @FXML
    public void initialize() {
        DivisionHead head = Session.getDivisionHead();
        service = new DivisionReviewService(head);
        headLabel.setText(head.getFullName() + "  |  " + head.getRoleName() + "  |  " + head.getDivisionName());

        ticketColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTicketId()));
        citizenColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCitizenName()));
        complaintCategoryColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategory()));
        complaintOperatorColumn.setCellValueFactory(c -> new SimpleStringProperty(Stores.operatorName(c.getValue().getOperatorId())));
        complaintStatusColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus().getLabel()));
        priorityColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPriority()));
        complaintDateColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.date(c.getValue().getDateFiled())));

        projectIdColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProjectId()));
        projectTitleColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitle()));
        projectStatusColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus().getLabel()));
        progressColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProgressPercent() + "%"));
        endDateColumn.setCellValueFactory(c -> new SimpleStringProperty(Formats.date(c.getValue().getEndDate())));

        refreshComplaints();
        refreshProjects();
    }

    private void refreshComplaints() {
        try {
            complaintTableView.getItems().setAll(service.searchComplaints(complaintSearchField.getText(),
                    complaintAllCheckBox.isSelected()));
            complaintSummaryLabel.setText(complaintTableView.getItems().size() + " case(s) shown");
        } catch (StorageException e) {
            AlertHelper.error("Data error", e.getMessage());
        }
    }

    private void refreshProjects() {
        try {
            projectTableView.getItems().setAll(service.searchProjects(projectSearchField.getText(),
                    projectAllCheckBox.isSelected()));
            projectSummaryLabel.setText(projectTableView.getItems().size() + " project(s) shown");
        } catch (StorageException e) {
            AlertHelper.error("Data error", e.getMessage());
        }
    }

    @FXML
    private void onSearchComplaints() {
        refreshComplaints();
    }

    @FXML
    private void onClearComplaints() {
        complaintSearchField.clear();
        complaintAllCheckBox.setSelected(false);
        refreshComplaints();
    }

    @FXML
    private void onOpenCase() {
        ComplaintCase selected = complaintTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertHelper.warning("Nothing selected", "Select a complaint case first.");
            return;
        }
        ComplaintCaseController controller = ViewNavigator.show("complaint-case-view.fxml", "Complaint Case Review");
        if (controller != null) {
            controller.loadCase(selected.getTicketId());
        }
    }

    @FXML
    private void onSearchProjects() {
        refreshProjects();
    }

    @FXML
    private void onClearProjects() {
        projectSearchField.clear();
        projectAllCheckBox.setSelected(false);
        refreshProjects();
    }

    @FXML
    private void onOpenProject() {
        Project selected = projectTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertHelper.warning("Nothing selected", "Select a project first.");
            return;
        }
        ProjectReviewController controller = ViewNavigator.show("project-review-view.fxml", "Project Review");
        if (controller != null) {
            controller.loadProject(selected.getProjectId());
        }
    }

    @FXML
    private void onSwitchToLicensingOfficer() {
        ViewNavigator.<LicensingDashboardController>show("licensing-dashboard-view.fxml", "Licensing Dashboard");
    }

    @FXML private void onGoal3() { ViewNavigator.showWith("goal-workspace-view.fxml", "Complaint Case Reopening", new ComplaintReopenController()); }
    @FXML private void onGoal4() { ViewNavigator.showWith("goal-workspace-view.fxml", "Corrective Action Follow-up", new CorrectiveActionController()); }
    @FXML private void onGoal5() { ViewNavigator.showWith("goal-workspace-view.fxml", "Project Extension Review", new ProjectExtensionController()); }
    @FXML private void onGoal6() { ViewNavigator.showWith("goal-workspace-view.fxml", "Operator Complaint Analysis", new OperatorAnalysisController()); }
    @FXML private void onGoal7() { ViewNavigator.showWith("goal-workspace-view.fxml", "Review Deadline Monitoring", new ReviewDeadlineController()); }
    @FXML private void onGoal8() { ViewNavigator.showWith("goal-workspace-view.fxml", "Division Performance Report", new DivisionReportController()); }
}
