package org.main.btrc_simulating_website_project;

import org.main.btrc_simulating_website_project.user.DivisionHead;
import org.main.btrc_simulating_website_project.user.LicensingOfficer;
import org.main.btrc_simulating_website_project.utility.DataBaseProcessor;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class HelloApplication extends Application {


    private static final String START_SCENE = "ComplaintInvestigationOfficerDashboard.fxml";

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(START_SCENE));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("BTRC");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
