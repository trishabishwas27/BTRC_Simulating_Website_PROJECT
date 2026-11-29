package org.main.btrc_simulating_website_project;

import org.main.btrc_simulating_website_project.nonuser.*;
import org.main.btrc_simulating_website_project.utility.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class ComplaintReviewController
{
    @javafx.fxml.FXML
    private TextField citizenTextField;
    @javafx.fxml.FXML
    private TextField operatorTextField;
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> priorityComboBox;
    @javafx.fxml.FXML
    private TextField descriptionTextField;
    @javafx.fxml.FXML
    private TableView<ComplaintCase> casesTableView;
    @javafx.fxml.FXML
    private TableColumn<ComplaintCase, String> ticketTableColumn;
    @javafx.fxml.FXML
    private TableColumn<ComplaintCase, String> citizenTableColumn;
    @javafx.fxml.FXML
    private TableColumn<ComplaintCase, String> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<ComplaintCase, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<ComplaintCase, String> priorityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<ComplaintCase, String> statusTableColumn;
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
    private ArrayList<ComplaintCase> allCases;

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
        ticketTableColumn.setCellValueFactory(new PropertyValueFactory<ComplaintCase, String>("ticketId"));
        citizenTableColumn.setCellValueFactory(new PropertyValueFactory<ComplaintCase, String>("citizenName"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<ComplaintCase, String>("category"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<ComplaintCase, String>("operator"));
        priorityTableColumn.setCellValueFactory(new PropertyValueFactory<ComplaintCase, String>("priority"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<ComplaintCase, String>("status"));

        categoryComboBox.getItems().addAll("Billing Dispute", "Poor Network Coverage", "Service Disconnection", "Data Package Mis-selling");
        priorityComboBox.getItems().addAll("High", "Medium", "Low");
        decisionComboBox.getItems().addAll("Approve Findings and Close Case", "Require Corrective Action",
                "Return for Further Investigation", "Escalate to Director");

        // show the details of the selected case in the box
        casesTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldCase, newCase) -> {
            if(newCase == null){
                detailsTextArea.setText("");
            }
            else{
                detailsTextArea.setText("Description: " + newCase.getDescription()
                        + "\nFiled on: " + newCase.getDateText()
                        + "\nLast review: " + (newCase.getReviewDecision().isEmpty() ? "none" : newCase.getReviewDecision()
                        + " | " + newCase.getReviewComments() + " | Action: " + newCase.getRequiredAction()));
            }
        });
        loadTable();
    }

    // reads the file and shows all the cases in the table
    private void loadTable(){
        allCases = DataBaseProcessor.loadAllComplaintCases();
        casesTableView.getItems().clear();
        casesTableView.getItems().addAll(allCases);
        detailsTextArea.setText("");
    }

    @javafx.fxml.FXML
    public void addCaseButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if(citizenTextField.getText().trim().isEmpty() || operatorTextField.getText().trim().isEmpty()
                || descriptionTextField.getText().trim().isEmpty()){
            messageLabel.setText("Citizen name, operator and description are required");
            return;
        }
        if(categoryComboBox.getValue() == null || priorityComboBox.getValue() == null){
            messageLabel.setText("Please select the category and the priority");
            return;
        }

        ComplaintCase c = new ComplaintCase(DataBaseProcessor.nextTicketId(), citizenTextField.getText().trim(),
                operatorTextField.getText().trim(), categoryComboBox.getValue(), priorityComboBox.getValue(),
                descriptionTextField.getText().trim(), headId, LocalDate.now());
        DataBaseProcessor.saveComplaintCase(c);

        citizenTextField.clear();
        operatorTextField.clear();
        descriptionTextField.clear();
        categoryComboBox.setValue(null);
        priorityComboBox.setValue(null);
        loadTable();
        messageLabel.setText("Case " + c.getTicketId() + " added");
    }

    @javafx.fxml.FXML
    public void submitReviewButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        ComplaintCase selected = casesTableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            messageLabel.setText("Please select a case from the table");
            return;
        }
        if(!selected.getStatus().equals("Escalated")){
            AlertBox.showError("This case does not need a review. Its status is: " + selected.getStatus());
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
        boolean actionNeeded = decision != null && !decision.equals("Approve Findings and Close Case");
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

        if(decision.equals("Approve Findings and Close Case")){
            selected.setStatus("Closed");
        }
        else if(decision.equals("Require Corrective Action")){
            selected.setStatus("Action Required");
        }
        else if(decision.equals("Return for Further Investigation")){
            selected.setStatus("Under Investigation");
        }
        else{
            selected.setStatus("Escalated to Director");
        }
        selected.setReviewDecision(decision);
        selected.setReviewComments(commentsTextArea.getText().trim());
        selected.setRequiredAction(actionTextField.getText().trim());
        DataBaseProcessor.rewriteAllComplaintCases(allCases);

        decisionComboBox.setValue(null);
        commentsTextArea.clear();
        actionTextField.clear();
        loadTable();
        AlertBox.showInfo("Review saved. The new status of " + selected.getTicketId() + " is: " + selected.getStatus());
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
