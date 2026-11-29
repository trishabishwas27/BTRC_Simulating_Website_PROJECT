package Farah_Bushra_2520877;

import org.main.btrc_simulating_website_project.HelloApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Helper {

    public static void newWindow(String path, String title)
            throws IOException {

        FXMLLoader fxmlLoader =
                new FXMLLoader(HelloApplication.class.getResource(path));

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = new Stage();

        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }
}