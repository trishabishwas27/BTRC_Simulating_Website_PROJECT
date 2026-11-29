package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import org.main.btrc_simulating_website_project.utility.SceneSwitcher;

public class DivisionHeadDashboardController
{
    @javafx.fxml.FXML
    private Label welcomeLabel;

    private int headId;

    public void receiveHeadId(int id){
        headId = id;
        welcomeLabel.setText("Welcome! Your ID: " + headId);
    }

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void complaintReviewButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "ComplaintReview.fxml", "Complaint Case Review");
            ComplaintReviewController nextController = myFxmlLoader.getController();
            nextController.receiveHeadId(headId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void projectReviewButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "ProjectReview.fxml", "Project Review");
            ProjectReviewController nextController = myFxmlLoader.getController();
            nextController.receiveHeadId(headId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    // no login page: this button shows the other user (User-7) dashboard
    @javafx.fxml.FXML
    public void switchToLicensingOfficerButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = SceneSwitcher.switchTo(actionEvent, "LicensingOfficerDashboard.fxml", "Licensing Officer Dashboard");
            LicensingOfficerDashboardController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(7001);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
