package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ServiceDisruptionOfficerDashboardController {

    @FXML
    private Label loggedInOfficerLabel;
    @FXML
    private Label ongoingOutagesLabel;

    @FXML
    public void initialize() {
    }

    @FXML
    public void outageTrackingButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "OutageHandling.fxml");
    }

    @FXML
    public void fieldTeamDispatchButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "FieldTeamDispatch.fxml");
    }

    @FXML
    public void disruptionAdvisoriesButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "DisruptionAdvisory.fxml");
    }

    @FXML
    public void qosSlaEvaluationButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "QosSlaEvaluation.fxml");
    }

    @FXML
    public void maintenanceApprovalsButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "MaintenanceApproval.fxml");
    }

    @FXML
    public void restorationVerificationButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "RestorationVerification.fxml");
    }

    @FXML
    public void regionalHotspotAnalysisButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "RegionalHotspotAnalysis.fxml");
    }

    @FXML
    public void postIncidentReviewsButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "PostIncidentReview.fxml");
    }
}
