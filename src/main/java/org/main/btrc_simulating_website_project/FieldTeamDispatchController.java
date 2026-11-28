package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class FieldTeamDispatchController
{
    @javafx.fxml.FXML
    private TableView<Object> deploymentTableTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> deploymentIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> triggerTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> locationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> fieldTeamTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> scheduledWindowTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> statusTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> triggerTypeComboBox;
    @javafx.fxml.FXML
    private TextField linkedReferenceIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> taskTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> priorityComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> divisionComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> districtComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> upazilaComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> fieldTeamComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> equipmentComboBox;
    @javafx.fxml.FXML
    private DatePicker scheduledStartDatePicker;
    @javafx.fxml.FXML
    private DatePicker scheduledEndDatePicker;
    @javafx.fxml.FXML
    private TextArea instructionsTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> newStatusComboBox;
    @javafx.fxml.FXML
    private DatePicker completionDateDatePicker;
    @javafx.fxml.FXML
    private TextArea outcomeSummaryTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        triggerTypeComboBox.getItems().addAll("Outage", "Complaint Hotspot", "QoS Breach", "Routine Check");
        taskTypeComboBox.getItems().addAll("Outage Verification", "Drive Test", "Signal Measurement");
        priorityComboBox.getItems().addAll("Normal", "High", "Urgent");
        newStatusComboBox.getItems().addAll("Dispatched", "Completed", "Cancelled");
    }

    @javafx.fxml.FXML
    public void newDeploymentButtonOnAction(ActionEvent actionEvent) {
        triggerTypeComboBox.setValue(null);
        linkedReferenceIdTextField.clear();
        taskTypeComboBox.setValue(null);
        priorityComboBox.setValue(null);
        divisionComboBox.setValue(null);
        districtComboBox.setValue(null);
        upazilaComboBox.setValue(null);
        fieldTeamComboBox.setValue(null);
        equipmentComboBox.setValue(null);
        scheduledStartDatePicker.setValue(null);
        scheduledEndDatePicker.setValue(null);
        instructionsTextArea.clear();
    }

    @javafx.fxml.FXML
    public void updateStatusButtonOnAction(ActionEvent actionEvent) {
        FieldTeamDispatch selected = (FieldTeamDispatch) deploymentTableTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            newStatusComboBox.setValue(selected.getStatus());
        }
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        triggerTypeComboBox.setValue(null);
        linkedReferenceIdTextField.clear();
        taskTypeComboBox.setValue(null);
        priorityComboBox.setValue(null);
        divisionComboBox.setValue(null);
        districtComboBox.setValue(null);
        upazilaComboBox.setValue(null);
        fieldTeamComboBox.setValue(null);
        equipmentComboBox.setValue(null);
        scheduledStartDatePicker.setValue(null);
        scheduledEndDatePicker.setValue(null);
        instructionsTextArea.clear();
    }

    @javafx.fxml.FXML
    public void submitDeploymentButtonOnAction(ActionEvent actionEvent) {
        String depId = "DEP-" + (deploymentTableTableView.getItems().size() + 101);

        FieldTeamDispatch dispatch = new FieldTeamDispatch(
                depId,
                triggerTypeComboBox.getValue(),
                linkedReferenceIdTextField.getText(),
                taskTypeComboBox.getValue(),
                priorityComboBox.getValue(),
                divisionComboBox.getValue(),
                districtComboBox.getValue(),
                upazilaComboBox.getValue(),
                fieldTeamComboBox.getValue(),
                equipmentComboBox.getValue(),
                scheduledStartDatePicker.getValue(),
                scheduledEndDatePicker.getValue(),
                instructionsTextArea.getText(),
                "Dispatched"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("FieldTeamDispatch.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(dispatch);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        deploymentTableTableView.getItems().add(dispatch);
    }

    @javafx.fxml.FXML
    public void saveStatusButtonOnAction(ActionEvent actionEvent) {
        FieldTeamDispatch selected = (FieldTeamDispatch) deploymentTableTableView.getSelectionModel().getSelectedItem();
        if (selected != null && newStatusComboBox.getValue() != null) {
            String updatedStatus = newStatusComboBox.getValue();
            selected.setStatus(updatedStatus);

            ArrayList<FieldTeamDispatch> dispatchList = new ArrayList<>();
            File f = new File("FieldTeamDispatch.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    FieldTeamDispatch d = (FieldTeamDispatch) ois.readObject();
                    if (d.getDeploymentId().equals(selected.getDeploymentId())) {
                        d.setStatus(updatedStatus);
                    }
                    dispatchList.add(d);
                }
            } catch (Exception e) {
                
            }

            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            try {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
                for (FieldTeamDispatch d : dispatchList) {
                    oos.writeObject(d);
                }
                oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            deploymentTableTableView.refresh();
            completionDateDatePicker.setValue(null);
            outcomeSummaryTextArea.clear();
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ServiceDisruptionOfficerDashboard.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

}