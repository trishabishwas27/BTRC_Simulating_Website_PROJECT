package org.main.btrc_simulating_website_project.utility;

import org.main.btrc_simulating_website_project.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneSwitcher {

    // loads the next FXML on the SAME stage (window) and returns the loader so the caller can reach the next controller
    public static FXMLLoader switchTo(ActionEvent actionEvent, String fxmlFile, String windowTitle) throws Exception {
        FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
        Scene nextScene = new Scene(myFxmlLoader.load());
        Stage currentStage = (Stage)((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.setTitle(windowTitle);
        currentStage.show();
        return myFxmlLoader;
    }
}
