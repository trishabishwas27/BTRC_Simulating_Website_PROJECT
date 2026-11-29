package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class FieldTeamDispatchController {

    @FXML
    private TableView<Object> deploymentTableTableView;
    @FXML
    private TableColumn<Object, String> deploymentIdTableColumn;
    @FXML
    private TableColumn<Object, String> triggerTableColumn;
    @FXML
    private TableColumn<Object, String> locationTableColumn;
    @FXML
    private TableColumn<Object, String> fieldTeamTableColumn;
    @FXML
    private TableColumn<Object, String> scheduledWindowTableColumn;
    @FXML
    private TableColumn<Object, String> statusTableColumn;
    @FXML
    private ComboBox<String> triggerTypeComboBox;
    @FXML
    private TextField linkedReferenceIdTextField;
    @FXML
    private ComboBox<String> taskTypeComboBox;
    @FXML
    private ComboBox<String> priorityComboBox;
    @FXML
    private ComboBox<String> divisionComboBox;
    @FXML
    private ComboBox<String> districtComboBox;
    @FXML
    private ComboBox<String> upazilaComboBox;
    @FXML
    private ComboBox<String> fieldTeamComboBox;
    @FXML
    private ComboBox<String> equipmentComboBox;
    @FXML
    private DatePicker scheduledStartDatePicker;
    @FXML
    private DatePicker scheduledEndDatePicker;
    @FXML
    private TextArea instructionsTextArea;
    @FXML
    private ComboBox<String> newStatusComboBox;
    @FXML
    private DatePicker completionDateDatePicker;
    @FXML
    private TextArea outcomeSummaryTextArea;

    @FXML
    public void initialize() {
        triggerTypeComboBox.getItems().addAll("Outage", "Complaint Hotspot", "QoS Breach", "Routine Check");
        taskTypeComboBox.getItems().addAll("Outage Verification", "Drive Test", "Signal Measurement");
        priorityComboBox.getItems().addAll("Normal", "High", "Urgent");
        newStatusComboBox.getItems().addAll("Dispatched", "Completed", "Cancelled");
        deploymentTableTableView.getItems().setAll(BinFileHandler.loadAll("FieldTeamDispatch.bin"));
    }

    @FXML
    public void newDeploymentButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void updateStatusButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void submitDeploymentButtonOnAction(ActionEvent actionEvent) {
        String depId = "DEP-" + (BinFileHandler.loadAll("FieldTeamDispatch.bin").size() + 101);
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
        BinFileHandler.save("FieldTeamDispatch.bin", dispatch);
        deploymentTableTableView.getItems().setAll(BinFileHandler.loadAll("FieldTeamDispatch.bin"));
    }

    @FXML
    public void saveStatusButtonOnAction(ActionEvent actionEvent) {
        FieldTeamDispatch selected = (FieldTeamDispatch) deploymentTableTableView.getSelectionModel().getSelectedItem();
        if (selected != null && newStatusComboBox.getValue() != null) {
            String updatedStatus = newStatusComboBox.getValue();
            BinFileHandler.<FieldTeamDispatch>updateWhere("FieldTeamDispatch.bin",
                    d -> d.getDeploymentId().equals(selected.getDeploymentId()),
                    d -> d.setStatus(updatedStatus));
            deploymentTableTableView.getItems().setAll(BinFileHandler.loadAll("FieldTeamDispatch.bin"));
        }
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }
}
