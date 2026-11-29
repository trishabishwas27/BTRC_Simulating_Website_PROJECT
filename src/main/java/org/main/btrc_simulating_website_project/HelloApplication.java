package org.main.btrc_simulating_website_project;

import javafx.application.Application;
import javafx.stage.Stage;
import org.main.btrc_simulating_website_project.controller.LicensingDashboardController;
import org.main.btrc_simulating_website_project.controller.ViewNavigator;
import org.main.btrc_simulating_website_project.service.SeedData;

import java.io.IOException;

/** The ONE Application class: prepares the data files and opens the Licensing Dashboard (no login page). */
public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        SeedData.ensureSampleData();
        ViewNavigator.setStage(stage);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        ViewNavigator.<LicensingDashboardController>show("licensing-dashboard-view.fxml", "Licensing Dashboard");
        stage.show();
    }
}
