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

public class DailyReportController
{
    @javafx.fxml.FXML
    private TextField reportDateTextField;
    @javafx.fxml.FXML
    private Label reportDateErrorLabel;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TableView<Object> reportTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> totalCallsTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> complaintsLoggedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> resolvedVsPendingTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> topCategoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> avgDurationTableColumn;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        reportDateErrorLabel.setText("");
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        totalCallsTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("totalCalls"));
        complaintsLoggedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("complaintsLogged"));
        resolvedVsPendingTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("resolvedVsPending"));
        topCategoryTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("topCategory"));
        avgDurationTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("avgDuration"));
    }

    @javafx.fxml.FXML
    public void generateReportButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        reportTableView.getItems().clear();
        LocalDate reportDate = null;
        try{
            reportDate = LocalDate.parse(reportDateTextField.getText().trim(), java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT));
        }
        catch(Exception e){
            reportDate = null;
        }
        if(reportDate == null){
            reportDateErrorLabel.setText("Report date must be a valid date in DD-MM-YYYY format");
            return;
        }
        if(reportDate.isAfter(LocalDate.now())){
            reportDateErrorLabel.setText("Report date cannot be in the future");
            return;
        }
        messageLabel.setText("No records found for the selected date");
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
