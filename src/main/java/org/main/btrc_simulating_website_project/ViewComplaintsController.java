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

public class ViewComplaintsController
{
    @javafx.fxml.FXML
    private DatePicker datePicker;
    @javafx.fxml.FXML
    private Label datePickerErrorLabel;
    @javafx.fxml.FXML
    private Label messageLabel;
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
    private TableColumn<Object, Object> timeLoggedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> statusTableColumn;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        datePickerErrorLabel.setText("");
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        complaintIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("complaintId"));
        callerNameTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("callerName"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operator"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("category"));
        timeLoggedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("timeLogged"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("status"));
    }

    @javafx.fxml.FXML
    public void loadComplaintsButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        complaintsTableView.getItems().clear();
        LocalDate chosenDate = datePicker.getValue();
        if(chosenDate == null){
            datePickerErrorLabel.setText("Please select a valid date");
            return;
        }
        if(chosenDate.isAfter(LocalDate.now())){
            new Alert(Alert.AlertType.ERROR, "Date cannot be in the future").showAndWait();
            return;
        }
        messageLabel.setText("No complaints found for the selected date");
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
