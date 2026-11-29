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

public class EscalateComplaintController
{
    @javafx.fxml.FXML
    private TableView<Object> complaintsTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> complaintIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> callerNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> dateLoggedTableColumn;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private Label complaintDetailsLabel;
    @javafx.fxml.FXML
    private TextArea reasonTextArea;
    @javafx.fxml.FXML
    private Label reasonErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> priorityComboBox;
    @javafx.fxml.FXML
    private Label priorityErrorLabel;
    @javafx.fxml.FXML
    private TextField deadlineTextField;
    @javafx.fxml.FXML
    private Label deadlineErrorLabel;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        messageLabel.setText("");
        reasonErrorLabel.setText("");
        priorityErrorLabel.setText("");
        deadlineErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        priorityComboBox.getItems().addAll("Normal", "High", "Urgent");
        complaintIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("complaintId"));
        callerNameTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("callerName"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operator"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("category"));
        dateLoggedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("dateLogged"));
        loadActiveComplaints();
        resetForm();
    }

    private Object selectedComplaint = null;

    private void loadActiveComplaints(){
        complaintsTableView.getItems().clear();
        messageLabel.setText("No open or in-progress complaints found");
    }

    private void resetForm(){
        selectedComplaint = null;
        complaintDetailsLabel.setText("Complaint Details:");
        reasonTextArea.clear();
        priorityComboBox.setValue(null);
        deadlineTextField.clear();
        reasonTextArea.setDisable(true);
        priorityComboBox.setDisable(true);
        deadlineTextField.setDisable(true);
    }

    @javafx.fxml.FXML
    public void selectComplaintButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if(complaintsTableView.getSelectionModel().getSelectedItem() == null){
            messageLabel.setText("Please select a complaint row first");
            return;
        }
    }

    @javafx.fxml.FXML
    public void submitEscalationButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        String reason = reasonTextArea.getText().trim();
        if(reason.isEmpty()){
            reasonErrorLabel.setText("Escalation reason is required");
            return;
        }
        if(priorityComboBox.getValue() == null){
            priorityErrorLabel.setText("Please select a priority");
            return;
        }
        LocalDate deadline = null;
        try{
            deadline = LocalDate.parse(deadlineTextField.getText().trim(), java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT));
        }
        catch(Exception e){
            deadline = null;
        }
        if(deadline == null){
            deadlineErrorLabel.setText("Deadline must be a valid date in DD-MM-YYYY format");
            return;
        }
        if(deadline.isBefore(LocalDate.now())){
            deadlineErrorLabel.setText("Deadline must be today or a future date");
            return;
        }
        AlertBox.showInfo("Complaint escalated successfully.");
        resetForm();
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setContentText("Discard the escalation form and return to the list?");
        if( confirmAlert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK ){
            clearMessages();
            resetForm();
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
