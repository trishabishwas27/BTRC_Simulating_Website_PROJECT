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

public class RecordCallController
{
    @javafx.fxml.FXML
    private TextField contactNumberTextField;
    @javafx.fxml.FXML
    private Label contactNumberErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> callTypeComboBox;
    @javafx.fxml.FXML
    private Label callTypeErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> callOutcomeComboBox;
    @javafx.fxml.FXML
    private Label callOutcomeErrorLabel;
    @javafx.fxml.FXML
    private TextField startTimeTextField;
    @javafx.fxml.FXML
    private Label startTimeErrorLabel;
    @javafx.fxml.FXML
    private TextField endTimeTextField;
    @javafx.fxml.FXML
    private Label endTimeErrorLabel;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        contactNumberErrorLabel.setText("");
        callTypeErrorLabel.setText("");
        callOutcomeErrorLabel.setText("");
        startTimeErrorLabel.setText("");
        endTimeErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        callTypeComboBox.getItems().addAll("Inbound", "Outbound", "Follow-up");
        callOutcomeComboBox.getItems().addAll("Information Provided", "Complaint Logged", "Callback Required", "Resolved on Call");
    }

    private void clearForm(){
        contactNumberTextField.clear();
        callTypeComboBox.setValue(null);
        callOutcomeComboBox.setValue(null);
        startTimeTextField.clear();
        endTimeTextField.clear();
        clearMessages();
    }

    @javafx.fxml.FXML
    public void saveCallRecordButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        String number = contactNumberTextField.getText().trim();
        if( !number.matches("01[0-9]{9}") ){
            contactNumberErrorLabel.setText("Contact number must be 11 digits and start with 01");
            return;
        }
        if(callTypeComboBox.getValue() == null){
            callTypeErrorLabel.setText("Please select the call type");
            return;
        }
        if(callOutcomeComboBox.getValue() == null){
            callOutcomeErrorLabel.setText("Please select the call outcome");
            return;
        }
        String startText = startTimeTextField.getText().trim();
        String endText = endTimeTextField.getText().trim();
        String timePattern = "([01][0-9]|2[0-3]):[0-5][0-9]";
        if( !startText.matches(timePattern) ){
            startTimeErrorLabel.setText("Start time must be a valid time in HH:MM format");
            return;
        }
        if( !endText.matches(timePattern) ){
            endTimeErrorLabel.setText("End time must be a valid time in HH:MM format");
            return;
        }
        int startMinutes = Integer.parseInt(startText.substring(0, 2)) * 60 + Integer.parseInt(startText.substring(3));
        int endMinutes = Integer.parseInt(endText.substring(0, 2)) * 60 + Integer.parseInt(endText.substring(3));
        if(endMinutes <= startMinutes){
            endTimeErrorLabel.setText("End time must be later than start time");
            return;
        }
        AlertBox.showInfo("Call recorded successfully. Duration: " + (endMinutes - startMinutes) + " minutes");
        clearForm();
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setContentText("Discard the form and return to the dashboard?");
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
