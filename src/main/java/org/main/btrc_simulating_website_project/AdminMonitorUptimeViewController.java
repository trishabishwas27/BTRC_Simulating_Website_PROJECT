package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AdminMonitorUptimeViewController {
    @FXML
    private TextField incidentIdTextField;
    @FXML
    private ComboBox<String> componentComboBox;
    @FXML
    private ComboBox<String> statusComboBox;
    @FXML
    private ComboBox<String> periodComboBox;
    @FXML
    private TextField noteTextField;
    @FXML
    private TableColumn<Object, String> col1;
    @FXML
    private TableColumn<Object, String> col2;
    @FXML
    private TableColumn<Object, String> col3;
    @FXML
    private TableColumn<Object, String> col4;
    @FXML
    private TableView<Object> dataTableView;

    @FXML
    public void initialize() {
        componentComboBox.getItems().addAll("Database", "Scheduled Jobs", "Storage", "Authentication", "External Interfaces");
        statusComboBox.getItems().addAll("Up", "Degraded", "Down");
        periodComboBox.getItems().addAll("24hr", "7d", "30d");
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("SystemAdministratorDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
