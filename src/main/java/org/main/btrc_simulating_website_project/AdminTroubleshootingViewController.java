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

public class AdminTroubleshootingViewController {
    @FXML
    private TextField issueIdTextField;
    @FXML
    private ComboBox<String> componentComboBox;
    @FXML
    private ComboBox<String> severityComboBox;
    @FXML
    private ComboBox<String> statusComboBox;
    @FXML
    private TextField resolutionTextField;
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
        componentComboBox.getItems().addAll("Database", "Storage", "Authentication", "Network", "API");
        severityComboBox.getItems().addAll("Low", "Medium", "High", "Critical");
        statusComboBox.getItems().addAll("In Progress", "Resolved", "Closed");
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
