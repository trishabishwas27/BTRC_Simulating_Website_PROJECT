package org.main.btrc_simulating_website_project.utility;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class AlertBox {

    public static void showError(String message){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(message);
        a.showAndWait();
    }

    public static void showInfo(String message){
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText(message);
        a.showAndWait();
    }

    // returns true if the user pressed OK, false if the user pressed Cancel
    public static boolean askConfirm(String message){
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText(message);
        if( a.showAndWait().get() == ButtonType.OK ){
            return true;
        }
        else{
            return false;
        }
    }
}
