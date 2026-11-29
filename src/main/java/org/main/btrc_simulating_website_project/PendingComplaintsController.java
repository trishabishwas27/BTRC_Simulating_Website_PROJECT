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

public class PendingComplaintsController
{
    @javafx.fxml.FXML
    private ComboBox<String> operatorFilterComboBox;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TableView<Object> pendingTableView;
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
    private TableColumn<Object, Object> daysPendingTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> flagTableColumn;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        operatorFilterComboBox.getItems().addAll("All", "Grameenphone", "Robi", "Banglalink", "Teletalk", "Other");
        complaintIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("complaintId"));
        callerNameTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("callerName"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operator"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("category"));
        dateLoggedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("dateLogged"));
        daysPendingTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("daysPending"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("status"));
        flagTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("flag"));
    }

    @javafx.fxml.FXML
    public void operatorFilterComboBoxOnAction(ActionEvent actionEvent) {
        clearMessages();
        pendingTableView.getItems().clear();
        messageLabel.setText("No pending complaints found.");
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
