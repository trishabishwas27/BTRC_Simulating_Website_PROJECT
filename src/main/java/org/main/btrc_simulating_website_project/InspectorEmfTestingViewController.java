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

public class InspectorEmfTestingViewController {
    @FXML
    private TextField towerIdTextField;
    @FXML
    private ComboBox<String> meterIdComboBox;
    @FXML
    private ComboBox<String> siteCategoryComboBox;
    @FXML
    private DatePicker testDatePicker;
    @FXML
    private TextField powerDensityTextField;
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
        meterIdComboBox.getItems().addAll("EMF-M01", "EMF-M02", "EMF-M03");
        siteCategoryComboBox.getItems().addAll("Residential", "School-Hospital", "Commercial", "Rural");
        testDatePicker.setValue(LocalDate.now());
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
