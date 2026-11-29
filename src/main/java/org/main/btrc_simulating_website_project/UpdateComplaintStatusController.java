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

public class UpdateComplaintStatusController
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
    private TableColumn<Object, Object> statusTableColumn;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private Label currentStatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> newStatusComboBox;
    @javafx.fxml.FXML
    private Label newStatusErrorLabel;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private Label remarksErrorLabel;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        messageLabel.setText("");
        newStatusErrorLabel.setText("");
        remarksErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        newStatusComboBox.getItems().addAll("In Progress", "Resolved");
        complaintIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("complaintId"));
        callerNameTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("callerName"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operator"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("category"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("status"));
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
        currentStatusLabel.setText("Current Status:");
        newStatusComboBox.setValue(null);
        remarksTextArea.clear();
        newStatusComboBox.setDisable(true);
        remarksTextArea.setDisable(true);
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
    public void saveStatusButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if(newStatusComboBox.getValue() == null){
            newStatusErrorLabel.setText("Please choose a new status");
            return;
        }
        String remarks = remarksTextArea.getText().trim();
        if(remarks.isEmpty()){
            remarksErrorLabel.setText("Remarks are required");
            return;
        }
        if(remarks.length() > 200){
            remarksErrorLabel.setText("Remarks cannot exceed 200 characters");
            return;
        }
        AlertBox.showInfo("Complaint status updated successfully.");
        resetForm();
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setContentText("Discard your changes and return to the complaint table?");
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
