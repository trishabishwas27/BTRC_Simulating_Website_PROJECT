package org.main.btrc_simulating_website_project.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/** Switches the view (FXML) shown in the one application window. */
public final class ViewNavigator {
    private static final String VIEW_FOLDER = "/org/main/btrc_simulating_website_project/";

    private static Stage stage;

    private ViewNavigator() { }

    public static void setStage(Stage primaryStage) { stage = primaryStage; }

    /** Same as show(), but the FXML has no fx:controller and the given controller object is used. */
    public static <T> T showWith(String fxmlName, String title, T controller) {
        try {
            FXMLLoader loader = new FXMLLoader(ViewNavigator.class.getResource(VIEW_FOLDER + fxmlName));
            loader.setController(controller);
            Parent root = loader.load();
            stage.getScene().setRoot(root);
            stage.setTitle("BTRC Simulation - " + title);
            return controller;
        } catch (IOException | RuntimeException e) {
            AlertHelper.error("Cannot open view", "The view " + fxmlName + " could not be loaded:\n" + e);
            e.printStackTrace();
            return null;
        }
    }

    /** Loads the FXML, shows it in the window and returns its controller (null if loading failed). */
    public static <T> T show(String fxmlName, String title) {
        try {
            URL location = ViewNavigator.class.getResource(VIEW_FOLDER + fxmlName);
            FXMLLoader loader = new FXMLLoader(location);
            Parent root = loader.load();
            if (stage.getScene() == null) {
                stage.setScene(new Scene(root, 1150, 760));
            } else {
                stage.getScene().setRoot(root);
            }
            stage.setTitle("BTRC Simulation - " + title);
            return loader.getController();
        } catch (IOException | RuntimeException e) {
            AlertHelper.error("Cannot open view", "The view " + fxmlName + " could not be loaded:\n" + e);
            e.printStackTrace();
            return null;
        }
    }
}
