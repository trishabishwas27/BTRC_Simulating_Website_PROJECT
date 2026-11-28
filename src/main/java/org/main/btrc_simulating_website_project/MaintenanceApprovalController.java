package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class MaintenanceApprovalController
{
    @javafx.fxml.FXML
    private TableView<Object> pendingMaintenanceRequestsTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> requestIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> targetAreaTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> affectedTechnologyTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> proposedWindowTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> estimatedImpactTableColumn;
    @javafx.fxml.FXML
    private Label conflictStatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> decisionComboBox;
    @javafx.fxml.FXML
    private DatePicker revisedStartDatePicker;
    @javafx.fxml.FXML
    private DatePicker revisedEndDatePicker;
    @javafx.fxml.FXML
    private TextArea officerInstructionsTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        decisionComboBox.getItems().addAll("Approve", "Approve with Off-Peak Reschedule", "Reject");
    }

    @javafx.fxml.FXML
    public void reviewRequestButtonOnAction(ActionEvent actionEvent) {
        MaintenanceRequest selected = (MaintenanceRequest) pendingMaintenanceRequestsTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            boolean hasConflict = false;
            File f = new File("Outage.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    ServiceDisruption sd = (ServiceDisruption) ois.readObject();
                    if (sd.getRegion().equalsIgnoreCase(selected.getTargetArea()) && sd.getStatus().equalsIgnoreCase("Active")) {
                        hasConflict = true;
                    }
                }
            } catch (Exception e) {

            }

            if (hasConflict) {
                conflictStatusLabel.setText("Conflict Detected in " + selected.getTargetArea());
            } else {
                conflictStatusLabel.setText("No Conflict Found");
            }
        }
    }

    @javafx.fxml.FXML
    public void submitDecisionButtonOnAction(ActionEvent actionEvent) {
        MaintenanceRequest selected = (MaintenanceRequest) pendingMaintenanceRequestsTableView.getSelectionModel().getSelectedItem();
        if (selected != null && decisionComboBox.getValue() != null) {
            String decision = decisionComboBox.getValue();
            selected.setStatus(decision);
            selected.setRevisedStart(revisedStartDatePicker.getValue());
            selected.setRevisedEnd(revisedEndDatePicker.getValue());
            selected.setOfficerInstructions(officerInstructionsTextArea.getText());

            ArrayList<MaintenanceRequest> requestList = new ArrayList<>();
            File f = new File("MaintenanceRequest.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    MaintenanceRequest mr = (MaintenanceRequest) ois.readObject();
                    if (mr.getRequestId().equals(selected.getRequestId())) {
                        mr.setStatus(decision);
                        mr.setRevisedStart(revisedStartDatePicker.getValue());
                        mr.setRevisedEnd(revisedEndDatePicker.getValue());
                        mr.setOfficerInstructions(officerInstructionsTextArea.getText());
                    }
                    requestList.add(mr);
                }
            } catch (Exception e) {

            }

            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            try {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
                for (MaintenanceRequest mr : requestList) {
                    oos.writeObject(mr);
                }
                oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            pendingMaintenanceRequestsTableView.refresh();
            decisionComboBox.setValue(null);
            revisedStartDatePicker.setValue(null);
            revisedEndDatePicker.setValue(null);
            officerInstructionsTextArea.clear();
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