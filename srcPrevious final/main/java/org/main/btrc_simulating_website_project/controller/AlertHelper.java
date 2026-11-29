package org.main.btrc_simulating_website_project.controller;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.Region;

import java.util.Optional;

/** Small helper that shows the Alert dialogs used by all controllers. */
public final class AlertHelper {

    private AlertHelper() { }

    public static void info(String title, String message) { show(Alert.AlertType.INFORMATION, title, message); }

    public static void warning(String title, String message) { show(Alert.AlertType.WARNING, title, message); }

    public static void error(String title, String message) { show(Alert.AlertType.ERROR, title, message); }

    /** Returns true when the user presses OK. */
    public static boolean confirm(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, message, ButtonType.OK, ButtonType.CANCEL);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        Optional<ButtonType> choice = alert.showAndWait();
        return choice.isPresent() && choice.get() == ButtonType.OK;
    }

    private static void show(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        alert.showAndWait();
    }
}
