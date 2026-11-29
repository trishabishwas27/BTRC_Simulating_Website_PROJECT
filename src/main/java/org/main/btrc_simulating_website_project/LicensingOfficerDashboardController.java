package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import org.main.btrc_simulating_website_project.utility.SceneSwitcher;

public class LicensingOfficerDashboardController
{
    @javafx.fxml.FXML
    private Label welcomeLabel;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
        welcomeLabel.setText("Welcome! Your ID: " + officerId);
    }

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void reviewApplicationButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "ReviewApplication.fxml", "Review License Application");
            ReviewApplicationController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void renewalProcessingButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "RenewalProcessing.fxml", "License Renewal Processing");
            RenewalProcessingController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    // no login page: this button shows the other user (User-8) dashboard
    @javafx.fxml.FXML
    public void switchToDivisionHeadButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "DivisionHeadDashboard.fxml", "Division Head Dashboard");
            DivisionHeadDashboardController nextController = myFxmlLoader.getController();
            nextController.receiveHeadId(8001);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
