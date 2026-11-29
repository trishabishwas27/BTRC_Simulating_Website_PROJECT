package org.main.btrc_simulating_website_project;

import org.main.btrc_simulating_website_project.nonuser.*;
import org.main.btrc_simulating_website_project.utility.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class ReviewApplicationController
{
    @javafx.fxml.FXML
    private TextField operatorTextField;
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private TableView<LicenseRequest> requestsTableView;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> requestIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> dateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> licenseNoTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> decisionComboBox;
    @javafx.fxml.FXML
    private TextArea notesTextArea;
    @javafx.fxml.FXML
    private Label messageLabel;

    private int officerId;
    private ArrayList<LicenseRequest> allRequests;      // the whole file; the table shows only the New Applications

    public void receiveOfficerId(int id){
        officerId = id;
    }

    @javafx.fxml.FXML
    public void initialize() {
        requestIdTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("requestId"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("operatorName"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("category"));
        dateTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("dateText"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("status"));
        licenseNoTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("licenseNumber"));

        categoryComboBox.getItems().addAll("ISP", "Mobile Network Operator", "Nationwide Telecom Services", "Tower Sharing Provider");
        decisionComboBox.getItems().addAll("Forward for Approval", "Request Additional Information", "Reject");
        loadTable();
    }

    // reads the file and shows the New Applications in the table
    private void loadTable(){
        allRequests = DataBaseProcessor.loadAllLicenseRequests();
        requestsTableView.getItems().clear();
        for(LicenseRequest r : allRequests){
            if(r.getRequestType().equals("New Application")){
                requestsTableView.getItems().add(r);
            }
        }
    }

    // returns the selected request or null (and shows the message)
    private LicenseRequest getSelectedRequest(){
        LicenseRequest selected = requestsTableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            messageLabel.setText("Please select an application from the table");
        }
        return selected;
    }

    @javafx.fxml.FXML
    public void addApplicationButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("");
        String operator = operatorTextField.getText().trim();
        if(operator.isEmpty()){
            messageLabel.setText("Operator name is required");
            return;
        }
        if(categoryComboBox.getValue() == null){
            messageLabel.setText("Please select a license category");
            return;
        }

        LicenseRequest r = new LicenseRequest(DataBaseProcessor.nextRequestId(), operator, "New Application",
                categoryComboBox.getValue(), "", "", officerId, LocalDate.now());
        DataBaseProcessor.saveLicenseRequest(r);

        operatorTextField.clear();
        categoryComboBox.setValue(null);
        loadTable();
        messageLabel.setText("Application " + r.getRequestId() + " added");
    }

    @javafx.fxml.FXML
    public void submitDecisionButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("");
        LicenseRequest selected = getSelectedRequest();
        if(selected == null){
            return;
        }
        if(!selected.getStatus().equals("Submitted")){
            AlertBox.showError("Review is only possible for status Submitted. This application is: " + selected.getStatus());
            return;
        }
        if(decisionComboBox.getValue() == null){
            messageLabel.setText("Please select a decision");
            return;
        }
        if(notesTextArea.getText().trim().length() < 10){
            messageLabel.setText("Review notes are required (at least 10 characters)");
            return;
        }
        if(!AlertBox.askConfirm("Submit the decision: " + decisionComboBox.getValue() + "?")){
            return;
        }

        String decision = decisionComboBox.getValue();
        if(decision.equals("Forward for Approval")){
            selected.setStatus("Pending Approval");
        }
        else if(decision.equals("Request Additional Information")){
            selected.setStatus("Info Requested");
        }
        else{
            selected.setStatus("Rejected");
        }
        selected.setDecision(decision);
        selected.setReviewNotes(notesTextArea.getText().trim());
        DataBaseProcessor.rewriteAllLicenseRequests(allRequests);

        notesTextArea.clear();
        decisionComboBox.setValue(null);
        loadTable();
        AlertBox.showInfo("Decision saved. New status: " + selected.getStatus());
    }

    // The approval is done by User-11 (another part of the project). This button only imitates it for the demo.
    @javafx.fxml.FXML
    public void simulateApprovalButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("");
        LicenseRequest selected = getSelectedRequest();
        if(selected == null){
            return;
        }
        if(!selected.getStatus().equals("Pending Approval")){
            AlertBox.showError("Only an application with status Pending Approval can be approved");
            return;
        }
        selected.setStatus("Approved");
        DataBaseProcessor.rewriteAllLicenseRequests(allRequests);
        loadTable();
        messageLabel.setText("Application " + selected.getRequestId() + " approved (simulated)");
    }

    @javafx.fxml.FXML
    public void issueLicenseButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("");
        LicenseRequest selected = getSelectedRequest();
        if(selected == null){
            return;
        }
        if(!selected.getStatus().equals("Approved")){
            AlertBox.showError("A license can only be issued for status Approved. This application is: " + selected.getStatus());
            return;
        }
        for(License l : DataBaseProcessor.loadAllLicenses()){
            if(l.getStatus().equals("Active") && l.getOperatorName().equals(selected.getOperatorName()) && l.getCategory().equals(selected.getCategory())){
                AlertBox.showError("This operator already has an active license (" + l.getLicenseNumber() + ") in this category");
                return;
            }
        }

        String licenseNumber = DataBaseProcessor.nextLicenseNumber();
        License newLicense = new License(licenseNumber, selected.getOperatorName(), selected.getCategory(),
                LocalDate.now(), LocalDate.now().plusYears(5), officerId);
        DataBaseProcessor.saveLicense(newLicense);

        selected.setStatus("Issued");
        selected.setLicenseNumber(licenseNumber);
        DataBaseProcessor.rewriteAllLicenseRequests(allRequests);
        loadTable();
        AlertBox.showInfo("License " + licenseNumber + " issued. It is valid until " + newLicense.getExpiryDate());
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "LicensingOfficerDashboard.fxml", "Licensing Officer Dashboard");
            LicensingOfficerDashboardController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
