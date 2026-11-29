package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class InspectorOnSiteInspectionViewController {
    @FXML
    private TextField inspectionIdTextField;
    @FXML
    private TextField siteIdTextField;
    @FXML
    private TextField locationTextField;
    @FXML
    private DatePicker inspectionDatePicker;
    @FXML
    private ComboBox<String> outcomeComboBox;
    @FXML
    private TableView<OnSiteInspection> inspectionTableView;
    @FXML
    private TableColumn<OnSiteInspection, String> inspectionIdColumn;
    @FXML
    private TableColumn<OnSiteInspection, String> siteIdColumn;
    @FXML
    private TableColumn<OnSiteInspection, String> locationColumn;
    @FXML
    private TableColumn<OnSiteInspection, LocalDate> inspectionDateColumn;
    @FXML
    private TableColumn<OnSiteInspection, String> outcomeColumn;

    private ArrayList<OnSiteInspection> inspectionList = new ArrayList<OnSiteInspection>();

    @FXML
    public void initialize() {
        inspectionDatePicker.setValue(LocalDate.now());
        outcomeComboBox.getItems().addAll("Compliant", "Non-Compliant", "Inconclusive");

        inspectionIdColumn.setCellValueFactory(new PropertyValueFactory<OnSiteInspection, String>("inspectionId"));
        siteIdColumn.setCellValueFactory(new PropertyValueFactory<OnSiteInspection, String>("siteId"));
        locationColumn.setCellValueFactory(new PropertyValueFactory<OnSiteInspection, String>("location"));
        inspectionDateColumn.setCellValueFactory(new PropertyValueFactory<OnSiteInspection, LocalDate>("inspectionDate"));
        outcomeColumn.setCellValueFactory(new PropertyValueFactory<OnSiteInspection, String>("outcome"));

        File f = new File("OnSiteInspection.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    OnSiteInspection obj = (OnSiteInspection) ois.readObject();
                    inspectionList.add(obj);
                    inspectionTableView.getItems().add(obj);
                }
            }
        } catch (Exception e) {
            if (ois != null) {
                try {
                    ois.close();
                } catch (Exception e2) {
                }
            }
        }
    }

    @FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
        if (inspectionIdTextField.getText().isEmpty() || siteIdTextField.getText().isEmpty()
                || locationTextField.getText().isEmpty() || inspectionDatePicker.getValue() == null
                || outcomeComboBox.getValue() == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill all fields.");
            a.showAndWait();
            return;
        }

        OnSiteInspection newInspection = new OnSiteInspection(
                inspectionIdTextField.getText(),
                siteIdTextField.getText(),
                locationTextField.getText(),
                inspectionDatePicker.getValue(),
                outcomeComboBox.getValue()
        );

        try {
            File f = new File("OnSiteInspection.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(newInspection);
            oos.close();

            inspectionList.add(newInspection);
            inspectionTableView.getItems().add(newInspection);

            inspectionIdTextField.clear();
            siteIdTextField.clear();
            locationTextField.clear();
            inspectionDatePicker.setValue(LocalDate.now());
            outcomeComboBox.setValue(null);

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Saved!");
            a.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void updateButtonOnAction(ActionEvent actionEvent) {
        String id = inspectionIdTextField.getText();
        if (id.isEmpty() || siteIdTextField.getText().isEmpty()
                || locationTextField.getText().isEmpty() || inspectionDatePicker.getValue() == null
                || outcomeComboBox.getValue() == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Enter Inspection ID and all updated fields.");
            a.showAndWait();
            return;
        }

        boolean found = false;
        for (OnSiteInspection item : inspectionList) {
            if (item.getInspectionId().equals(id)) {
                item.setSiteId(siteIdTextField.getText());
                item.setLocation(locationTextField.getText());
                item.setInspectionDate(inspectionDatePicker.getValue());
                item.setOutcome(outcomeComboBox.getValue());
                found = true;
                break;
            }
        }

        if (!found) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Inspection ID not found.");
            a.showAndWait();
            return;
        }

        try {
            File f = new File("OnSiteInspection.bin");
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            for (OnSiteInspection item : inspectionList) {
                oos.writeObject(item);
            }
            oos.close();

            inspectionTableView.refresh();

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Updated!");
            a.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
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
