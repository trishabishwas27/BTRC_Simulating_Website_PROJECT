package org.main.btrc_simulating_website_project;

import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class InspectorRuralCoverageViewController {
    @FXML
    private ComboBox<String> operatorComboBox;
    @FXML
    private ComboBox<String> technologyComboBox;
    @FXML
    private TextField areaTextField;
    @FXML
    private DatePicker auditDatePicker;
    @FXML
    private TextField signalTextField;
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
        operatorComboBox.getItems().addAll("Grameenphone", "Robi", "Banglalink", "Teletalk");
        technologyComboBox.getItems().addAll("2G", "3G", "4G");
        auditDatePicker.setValue(LocalDate.now());
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("FieldInspectorDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
