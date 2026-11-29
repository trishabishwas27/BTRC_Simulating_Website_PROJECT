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

public class CallCenterAgentDashboardController
{
    @javafx.fxml.FXML
    private Label welcomeLabel;

    private int agentId;

    public void receiveAgentId(int id){
        agentId = id;
        welcomeLabel.setText("Welcome! Your ID: " + agentId);
    }

    @javafx.fxml.FXML
    public void initialize() {
    }

    // loads the next FXML on the SAME stage (window) and returns the loader so the caller can reach the next controller
    private FXMLLoader switchTo(ActionEvent actionEvent, String fxmlFile, String windowTitle) throws Exception {
        FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
        Scene nextScene = new Scene(myFxmlLoader.load());
        Stage currentStage = (Stage)((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.setTitle(windowTitle);
        currentStage.show();
        return myFxmlLoader;
    }

    @javafx.fxml.FXML
    public void logComplaintButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "LogComplaint.fxml", "Log Complaint");
            LogComplaintController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void viewComplaintsButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "ViewComplaints.fxml", "View Complaints");
            ViewComplaintsController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void searchComplaintButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "SearchComplaint.fxml", "Search Complaint");
            SearchComplaintController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void updateComplaintStatusButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "UpdateComplaintStatus.fxml", "Update Complaint Status");
            UpdateComplaintStatusController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void escalateComplaintButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "EscalateComplaint.fxml", "Escalate Complaint");
            EscalateComplaintController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void recordCallButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "RecordCall.fxml", "Record Call");
            RecordCallController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void pendingComplaintsButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "PendingComplaints.fxml", "Pending Complaints");
            PendingComplaintsController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void dailyReportButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "DailyReport.fxml", "Daily Report");
            DailyReportController nextController = myFxmlLoader.getController();
            nextController.receiveAgentId(agentId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
