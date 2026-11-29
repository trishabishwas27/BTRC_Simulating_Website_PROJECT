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

public class SearchComplaintController
{
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private Label searchErrorLabel;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TableView<Object> complaintsTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> complaintIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> callerNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> contactNumberTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> dateLoggedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> statusTableColumn;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        searchErrorLabel.setText("");
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        complaintIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("complaintId"));
        callerNameTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("callerName"));
        contactNumberTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("callerNumber"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operator"));
        categoryTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("category"));
        dateLoggedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("dateLogged"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("status"));
    }

    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        complaintsTableView.getItems().clear();
        String searchText = searchTextField.getText().trim();
        if(searchText.isEmpty()){
            searchErrorLabel.setText("Please enter a Complaint ID or contact number");
            return;
        }
        messageLabel.setText("No complaint records found matching your search.");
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
