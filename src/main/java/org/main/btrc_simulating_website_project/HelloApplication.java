package org.main.btrc_simulating_website_project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage defaultStage) throws IOException {
        // Opens the Call Center Agent Dashboard directly.
        // To open the Finance Officer dashboard instead, use "FinanceOfficerDashboard.fxml"
        // and FinanceOfficerDashboardController.receiveOfficerId(...)
        FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CallCenterAgentDashboard.fxml"));
        Scene scene = new Scene(myFxmlLoader.load());
        defaultStage.setTitle("Call Center Agent Dashboard");
        defaultStage.setScene(scene);
        defaultStage.show();

        // TODO: the team's universal login will find the real user and send its ID.
        CallCenterAgentDashboardController dashboardController = myFxmlLoader.getController();
        dashboardController.receiveAgentId(3001);
    }

    public static void main(String[] args) {
        launch();
    }
}
