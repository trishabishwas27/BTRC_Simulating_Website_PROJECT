package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;

public class LogComplaintController
{
    @javafx.fxml.FXML
    private TextField contactNumberTextField;
    @javafx.fxml.FXML
    private Label contactNumberErrorLabel;
    @javafx.fxml.FXML
    private TextField callerNameTextField;
    @javafx.fxml.FXML
    private Label callerNameErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> operatorComboBox;
    @javafx.fxml.FXML
    private Label operatorErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private Label categoryErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> priorityComboBox;
    @javafx.fxml.FXML
    private Label priorityErrorLabel;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private Label descriptionErrorLabel;
    @javafx.fxml.FXML
    private Label sourceLabel;
    @javafx.fxml.FXML
    private Label loggedByLabel;
    @javafx.fxml.FXML
    private TableView<Object> recentComplaintsTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> complaintIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> dateLoggedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> statusTableColumn;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
        loggedByLabel.setText("Logged By (Agent ID): " + id);
    }

    // clears every red message on this screen
    private void clearMessages(){
        contactNumberErrorLabel.setText("");
        callerNameErrorLabel.setText("");
        operatorErrorLabel.setText("");
        categoryErrorLabel.setText("");
        priorityErrorLabel.setText("");
        descriptionErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        operatorComboBox.getItems().addAll("Grameenphone", "Robi", "Banglalink", "Teletalk", "Other");
        categoryComboBox.getItems().addAll("Network Issue", "Billing Dispute", "Internet Speed", "SIM Registration", "Other");
        priorityComboBox.getItems().addAll("Normal", "High", "Urgent");
        complaintIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("complaintId"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("category"));
        dateLoggedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("dateLogged"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("status"));
    }

    private String checkedNumber = "";

    private void clearForm(){
        contactNumberTextField.clear();
        callerNameTextField.clear();
        operatorComboBox.setValue(null);
        categoryComboBox.setValue(null);
        priorityComboBox.setValue(null);
        descriptionTextArea.clear();
        recentComplaintsTableView.getItems().clear();
        clearMessages();
        checkedNumber = "";
    }

    @javafx.fxml.FXML
    public void checkCallerButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        recentComplaintsTableView.getItems().clear();
        String number = contactNumberTextField.getText().trim();
        if( !number.matches("01[0-9]{9}") ){
            contactNumberErrorLabel.setText("Contact number must be 11 digits and start with 01");
            return;
        }
        callerNameErrorLabel.setText("Caller is not registered. Please enter the caller name");
    }

    @javafx.fxml.FXML
    public void submitComplaintButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        String number = contactNumberTextField.getText().trim();
        if( !number.matches("01[0-9]{9}") ){
            contactNumberErrorLabel.setText("Contact number must be 11 digits and start with 01");
            return;
        }
        if( callerNameTextField.getText().trim().isEmpty() ){
            callerNameErrorLabel.setText("Caller name is required");
            return;
        }
        if(operatorComboBox.getValue() == null){
            operatorErrorLabel.setText("Please select the telecom operator");
            return;
        }
        if(categoryComboBox.getValue() == null){
            categoryErrorLabel.setText("Please select the complaint category");
            return;
        }
        if(priorityComboBox.getValue() == null){
            priorityErrorLabel.setText("Please select the priority");
            return;
        }
        String description = descriptionTextArea.getText().trim();
        if(description.isEmpty()){
            descriptionErrorLabel.setText("Description cannot be blank");
            return;
        }
        if(description.length() > 300){
            descriptionErrorLabel.setText("Description cannot exceed 300 characters");
            return;
        }
        AlertBox.showInfo("Complaint logged successfully.");
        clearForm();
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setContentText("Discard all entered data and return to the dashboard?");
        if( confirmAlert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK ){
            clearForm();
            backToDashboardButtonOnAction(actionEvent);
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CallCenterAgentDashboard.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage)((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.setTitle("Call Center Agent Dashboard");
            currentStage.show();

            CallCenterAgentDashboardController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
