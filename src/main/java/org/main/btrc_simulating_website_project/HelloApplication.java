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
    @Override
    public void start(Stage defaultStage) throws IOException {
        // sample licenses are needed by the renewal screen (the license registry is made by another part of the project)
        DataBaseProcessor.createSampleLicensesIfNeeded();

        // There is NO login page. The Licensing Officer (User-7) dashboard opens first,
        // the Division Head (User-8) dashboard is opened with the button on the dashboard.
        // User is abstract, so the handle is of type LicensingOfficer but we could also keep it as User
        LicensingOfficer officer = new LicensingOfficer(
                7001, "Test Officer", "Male", "Dhaka", "officer@btrc.gov.bd",
                LocalDate.of(1990, 1, 1), "abc123"
        );
        System.out.println(officer.toString());

        FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LicensingOfficerDashboard.fxml"));
        Scene scene = new Scene(myFxmlLoader.load());
        defaultStage.setTitle("Licensing Officer Dashboard");
        defaultStage.setScene(scene);
        defaultStage.show();

        LicensingOfficerDashboardController dashboardController = myFxmlLoader.getController();
        dashboardController.receiveOfficerId(officer.getId());
    }

    public static void main(String[] args) {
        launch();
    }
}
