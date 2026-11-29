package org.main.btrc_simulating_website_project;

import org.main.btrc_simulating_website_project.nonuser.*;
import org.main.btrc_simulating_website_project.utility.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class RenewalProcessingController
{
    @javafx.fxml.FXML
    private ComboBox<String> licenseComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> typeComboBox;
    @javafx.fxml.FXML
    private TextField detailsTextField;
    @javafx.fxml.FXML
    private TableView<LicenseRequest> requestsTableView;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> requestIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> typeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> licenseTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> detailsTableColumn;
    @javafx.fxml.FXML
    private TableColumn<LicenseRequest, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableView<License> licensesTableView;
    @javafx.fxml.FXML
    private TableColumn<License, String> licenseNoTableColumn;
    @javafx.fxml.FXML
    private TableColumn<License, String> holderTableColumn;
    @javafx.fxml.FXML
    private TableColumn<License, String> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<License, String> expiryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<License, String> licenseStatusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<License, String> historyTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> decisionComboBox;
    @javafx.fxml.FXML
    private TextArea notesTextArea;
    @javafx.fxml.FXML
    private Label messageLabel;

    private int officerId;
    private ArrayList<LicenseRequest> allRequests;      // the whole file; the table shows only Renewal / Transfer / Amendment
    private ArrayList<License> allLicenses;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    @javafx.fxml.FXML
    public void initialize() {
        requestIdTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("requestId"));
        typeTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("requestType"));
        licenseTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("linkedLicense"));
        detailsTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("details"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<LicenseRequest, String>("status"));

        licenseNoTableColumn.setCellValueFactory(new PropertyValueFactory<License, String>("licenseNumber"));
        holderTableColumn.setCellValueFactory(new PropertyValueFactory<License, String>("operatorName"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<License, String>("category"));
        expiryTableColumn.setCellValueFactory(new PropertyValueFactory<License, String>("expiryText"));
        licenseStatusTableColumn.setCellValueFactory(new PropertyValueFactory<License, String>("status"));
        historyTableColumn.setCellValueFactory(new PropertyValueFactory<License, String>("history"));

        typeComboBox.getItems().addAll("Renewal", "Transfer", "Amendment");
        decisionComboBox.getItems().addAll("Forward for Approval", "Request Additional Information", "Reject");
        loadTables();
    }

    // reads both files and shows them in the two tables
    private void loadTables(){
        allRequests = DataBaseProcessor.loadAllLicenseRequests();
        allLicenses = DataBaseProcessor.loadAllLicenses();

        requestsTableView.getItems().clear();
        for(LicenseRequest r : allRequests){
            if(!r.getRequestType().equals("New Application")){
                requestsTableView.getItems().add(r);
            }
        }

        licensesTableView.getItems().clear();
        licensesTableView.getItems().addAll(allLicenses);

        licenseComboBox.getItems().clear();
        for(License l : allLicenses){
            licenseComboBox.getItems().add(l.getLicenseNumber());
        }
    }

    private License findLicense(String licenseNumber){
        for(License l : allLicenses){
            if(l.getLicenseNumber().equals(licenseNumber)){
                return l;
            }
        }
        return null;
    }

    private LicenseRequest getSelectedRequest(){
        LicenseRequest selected = requestsTableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            messageLabel.setText("Please select a request from the first table");
        }
        return selected;
    }

    @javafx.fxml.FXML
    public void addRequestButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("");
        if(licenseComboBox.getValue() == null){
            messageLabel.setText("Please select a license");
            return;
        }
        if(typeComboBox.getValue() == null){
            messageLabel.setText("Please select the request type");
            return;
        }
        String details = detailsTextField.getText().trim();
        if(details.isEmpty()){
            messageLabel.setText("Details are required");
            return;
        }

        License license = findLicense(licenseComboBox.getValue());
        String type = typeComboBox.getValue();

        // the license must still be open for changes
        if(!license.getStatus().equals("Active")){
            AlertBox.showError("The license " + license.getLicenseNumber() + " is not Active (" + license.getStatus() + ")");
            return;
        }
        // only one open request for a license
        for(LicenseRequest r : allRequests){
            boolean open = !r.getStatus().equals("Completed") && !r.getStatus().equals("Rejected");
            if(open && r.getLinkedLicense().equals(license.getLicenseNumber())){
                AlertBox.showError("Another request (" + r.getRequestId() + ") is already open for this license");
                return;
            }
        }
        // check the details of each type
        if(type.equals("Renewal")){
            LocalDate newExpiry = InputChecker.parseDate(details);
            if(newExpiry == null){
                messageLabel.setText("For a renewal the details must be the new expiry date: DD-MM-YYYY");
                return;
            }
            if(!newExpiry.isAfter(license.getExpiryDate())){
                messageLabel.setText("The new expiry date must be after the current expiry date (" + InputChecker.dateToText(license.getExpiryDate()) + ")");
                return;
            }
        }
        if(type.equals("Transfer") && details.equals(license.getOperatorName())){
            messageLabel.setText("The new holder must be different from the current holder");
            return;
        }

        LicenseRequest r = new LicenseRequest(DataBaseProcessor.nextRequestId(), license.getOperatorName(), type,
                license.getCategory(), license.getLicenseNumber(), details, officerId, LocalDate.now());
        DataBaseProcessor.saveLicenseRequest(r);

        licenseComboBox.setValue(null);
        typeComboBox.setValue(null);
        detailsTextField.clear();
        loadTables();
        messageLabel.setText("Request " + r.getRequestId() + " added");
    }

    @javafx.fxml.FXML
    public void submitDecisionButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("");
        LicenseRequest selected = getSelectedRequest();
        if(selected == null){
            return;
        }
        if(!selected.getStatus().equals("Submitted")){
            AlertBox.showError("Review is only possible for status Submitted. This request is: " + selected.getStatus());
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
        loadTables();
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
            AlertBox.showError("Only a request with status Pending Approval can be approved");
            return;
        }
        selected.setStatus("Approved");
        DataBaseProcessor.rewriteAllLicenseRequests(allRequests);
        loadTables();
        messageLabel.setText("Request " + selected.getRequestId() + " approved (simulated)");
    }

    @javafx.fxml.FXML
    public void applyChangeButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("");
        LicenseRequest selected = getSelectedRequest();
        if(selected == null){
            return;
        }
        if(!selected.getStatus().equals("Approved")){
            AlertBox.showError("Only an Approved request can be applied. This request is: " + selected.getStatus());
            return;
        }
        License license = findLicense(selected.getLinkedLicense());
        if(license == null){
            AlertBox.showError("The license " + selected.getLinkedLicense() + " was not found");
            return;
        }

        // the old information is kept in the history of the license
        String type = selected.getRequestType();
        if(type.equals("Renewal")){
            LocalDate newExpiry = InputChecker.parseDate(selected.getDetails());
            license.addHistory(LocalDate.now() + " Renewal: expiry " + license.getExpiryDate() + " -> " + newExpiry);
            license.setExpiryDate(newExpiry);
        }
        else if(type.equals("Transfer")){
            license.addHistory(LocalDate.now() + " Transfer: holder " + license.getOperatorName() + " -> " + selected.getDetails());
            license.setOperatorName(selected.getDetails());
        }
        else{
            license.addHistory(LocalDate.now() + " Amendment: category " + license.getCategory() + " -> " + selected.getDetails());
            license.setCategory(selected.getDetails());
        }
        DataBaseProcessor.rewriteAllLicenses(allLicenses);

        selected.setStatus("Completed");
        DataBaseProcessor.rewriteAllLicenseRequests(allRequests);
        loadTables();
        AlertBox.showInfo("The approved change was applied to license " + license.getLicenseNumber());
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
