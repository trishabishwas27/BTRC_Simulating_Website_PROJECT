package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class MaintenanceApprovalController {

    @FXML
    private TableView<Object> pendingMaintenanceRequestsTableView;
    @FXML
    private TableColumn<Object, String> requestIdTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> targetAreaTableColumn;
    @FXML
    private TableColumn<Object, String> affectedTechnologyTableColumn;
    @FXML
    private TableColumn<Object, String> proposedWindowTableColumn;
    @FXML
    private TableColumn<Object, String> estimatedImpactTableColumn;
    @FXML
    private Label conflictStatusLabel;
    @FXML
    private ComboBox<String> decisionComboBox;
    @FXML
    private DatePicker revisedStartDatePicker;
    @FXML
    private DatePicker revisedEndDatePicker;
    @FXML
    private TextArea officerInstructionsTextArea;

    @FXML
    public void initialize() {
        decisionComboBox.getItems().addAll("Approve", "Approve with Off-Peak Reschedule", "Reject");
        pendingMaintenanceRequestsTableView.getItems().setAll(BinFileHandler.loadAll("MaintenanceRequest.bin"));
    }

    @FXML
    public void reviewRequestButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void submitDecisionButtonOnAction(ActionEvent actionEvent) {
        MaintenanceRequest selected = (MaintenanceRequest) pendingMaintenanceRequestsTableView.getSelectionModel().getSelectedItem();
        if (selected != null && decisionComboBox.getValue() != null) {
            String decision = decisionComboBox.getValue();
            BinFileHandler.<MaintenanceRequest>updateWhere("MaintenanceRequest.bin",
                    mr -> mr.getRequestId().equals(selected.getRequestId()),
                    mr -> {
                        mr.setStatus(decision);
                        mr.setRevisedStart(revisedStartDatePicker.getValue());
                        mr.setRevisedEnd(revisedEndDatePicker.getValue());
                        mr.setOfficerInstructions(officerInstructionsTextArea.getText());
                    });
            pendingMaintenanceRequestsTableView.getItems().setAll(BinFileHandler.loadAll("MaintenanceRequest.bin"));
        }
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }
}
