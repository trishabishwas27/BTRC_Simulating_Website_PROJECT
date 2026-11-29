package org.main.btrc_simulating_website_project;

import org.main.btrc_simulating_website_project.nonuser.*;
import org.main.btrc_simulating_website_project.utility.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class ProjectReviewController
{
    @javafx.fxml.FXML
    private TextField titleTextField;
    @javafx.fxml.FXML
    private TextField progressTextField;
    @javafx.fxml.FXML
    private TableView<Project> projectsTableView;
    @javafx.fxml.FXML
    private TableColumn<Project, String> projectIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Project, String> titleTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Project, String> divisionTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Project, String> progressTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Project, String> statusTableColumn;
    @javafx.fxml.FXML
    private TextArea detailsTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> decisionComboBox;
    @javafx.fxml.FXML
    private Label decisionErrorLabel;
    @javafx.fxml.FXML
    private TextArea commentsTextArea;
    @javafx.fxml.FXML
    private Label commentsErrorLabel;
    @javafx.fxml.FXML
    private TextField actionTextField;
    @javafx.fxml.FXML
    private Label actionErrorLabel;
    @javafx.fxml.FXML
    private Label messageLabel;

    private int headId;
    private ArrayList<Project> allProjects;

    public void receiveHeadId(int id){
        headId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        decisionErrorLabel.setText("");
        commentsErrorLabel.setText("");
        actionErrorLabel.setText("");
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        projectIdTableColumn.setCellValueFactory(new PropertyValueFactory<Project, String>("projectId"));
        titleTableColumn.setCellValueFactory(new PropertyValueFactory<Project, String>("title"));
        divisionTableColumn.setCellValueFactory(new PropertyValueFactory<Project, String>("division"));
        progressTableColumn.setCellValueFactory(new PropertyValueFactory<Project, String>("progressText"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Project, String>("status"));

        decisionComboBox.getItems().addAll("Approve Project Progress", "Request Revision", "Put Project On Hold", "Reject Project");

        // show the last review of the selected project in the box
        projectsTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldProject, newProject) -> {
            if(newProject == null){
                detailsTextArea.setText("");
            }
            else{
                detailsTextArea.setText("Created on: " + newProject.getDateText()
                        + "\nLast review: " + (newProject.getReviewDecision().isEmpty() ? "none" : newProject.getReviewDecision()
                        + " | " + newProject.getReviewComments() + " | Action: " + newProject.getRequiredAction()));
            }
        });
        loadTable();
    }

    // reads the file and shows all the projects in the table
    private void loadTable(){
        allProjects = DataBaseProcessor.loadAllProjects();
        projectsTableView.getItems().clear();
        projectsTableView.getItems().addAll(allProjects);
        detailsTextArea.setText("");
    }

    @javafx.fxml.FXML
    public void addProjectButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if(titleTextField.getText().trim().isEmpty()){
            messageLabel.setText("Project title is required");
            return;
        }
        if(!InputChecker.isNumberBetween(progressTextField.getText(), 0, 100)){
            messageLabel.setText("Progress must be a whole number from 0 to 100");
            return;
        }

        Project p = new Project(DataBaseProcessor.nextProjectId(), titleTextField.getText().trim(),
                "Licensing and Compliance Division", Integer.parseInt(progressTextField.getText().trim()), headId, LocalDate.now());
        DataBaseProcessor.saveProject(p);

        titleTextField.clear();
        progressTextField.clear();
        loadTable();
        messageLabel.setText("Project " + p.getProjectId() + " added");
    }

    @javafx.fxml.FXML
    public void submitReviewButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        Project selected = projectsTableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            messageLabel.setText("Please select a project from the table");
            return;
        }
        if(!selected.getStatus().equals("Pending Review")){
            AlertBox.showError("This project is not available for review. Its status is: " + selected.getStatus());
            return;
        }

        // check every field, one message under each field
        boolean allCorrect = true;
        String decision = decisionComboBox.getValue();
        if(decision == null){
            decisionErrorLabel.setText("Please select a decision");
            allCorrect = false;
        }
        if(commentsTextArea.getText().trim().length() < 20){
            commentsErrorLabel.setText("Comments must have at least 20 characters");
            allCorrect = false;
        }
        boolean actionNeeded = decision != null && !decision.equals("Approve Project Progress");
        if(actionNeeded && actionTextField.getText().trim().isEmpty()){
            actionErrorLabel.setText("Please write the required action");
            allCorrect = false;
        }
        if(!allCorrect){
            return;
        }
        if(!AlertBox.askConfirm("Submit the review: " + decision + "?")){
            return;
        }

        if(decision.equals("Approve Project Progress")){
            selected.setStatus("Approved");
        }
        else if(decision.equals("Request Revision")){
            selected.setStatus("Revision Requested");
        }
        else if(decision.equals("Put Project On Hold")){
            selected.setStatus("On Hold");
        }
        else{
            selected.setStatus("Rejected");
        }
        selected.setReviewDecision(decision);
        selected.setReviewComments(commentsTextArea.getText().trim());
        selected.setRequiredAction(actionTextField.getText().trim());
        DataBaseProcessor.rewriteAllProjects(allProjects);

        decisionComboBox.setValue(null);
        commentsTextArea.clear();
        actionTextField.clear();
        loadTable();
        AlertBox.showInfo("Review saved. The new status of " + selected.getProjectId() + " is: " + selected.getStatus());
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "DivisionHeadDashboard.fxml", "Division Head Dashboard");
            DivisionHeadDashboardController nextController = myFxmlLoader.getController();
            nextController.receiveHeadId(headId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
