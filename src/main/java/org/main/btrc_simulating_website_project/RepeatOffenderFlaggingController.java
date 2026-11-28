package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;

public class RepeatOffenderFlaggingController
{
    @javafx.fxml.FXML
    private TableView<Object> repeatOffenderMonitoringTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> offenseCountTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> thresholdStatusTableColumn;
    @javafx.fxml.FXML
    private TableView<Object> offenseHistoryTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> warningIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> serviceCategoryTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> enforcementActionComboBox;
    @javafx.fxml.FXML
    private TextArea escalationJustificationTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        enforcementActionComboBox.getItems().addAll("Financial Penalty Review", "Special Audit", "License Show-Cause");
    }

    @javafx.fxml.FXML
    public void inspectOffenseHistoryButtonOnAction(ActionEvent actionEvent) {
        RepeatOffenderFlag selected = (RepeatOffenderFlag) repeatOffenderMonitoringTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            offenseHistoryTableView.getItems().clear();
            File f = new File("Complaint.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Complaint c = (Complaint) ois.readObject();
                    if (c.getOperator().equals(selected.getOperator())) {
                        offenseHistoryTableView.getItems().add(c);
                    }
                }
            } catch (Exception e) {
                // ফাইল রিডিং শেষ
            }
        }
    }

    @javafx.fxml.FXML
    public void flagAsRepeatOffenderButtonOnAction(ActionEvent actionEvent) {
        RepeatOffenderFlag selected = (RepeatOffenderFlag) repeatOffenderMonitoringTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setThresholdStatus("Flagged - Repeat Offender");
            repeatOffenderMonitoringTableView.refresh();
        }
    }

    @javafx.fxml.FXML
    public void submitFlagButtonOnAction(ActionEvent actionEvent) {
        RepeatOffenderFlag selected = (RepeatOffenderFlag) repeatOffenderMonitoringTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setThresholdStatus("Flagged - Escalated");
            selected.setEnforcementAction(enforcementActionComboBox.getValue());
            selected.setEscalationJustification(escalationJustificationTextArea.getText());

            File f = null;
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;

            try {
                f = new File("RepeatOffenderFlag.bin");
                if (f.exists()) {
                    fos = new FileOutputStream(f, true);
                    oos = new AppendableObjectOutputStream(fos);
                } else {
                    fos = new FileOutputStream(f);
                    oos = new ObjectOutputStream(fos);
                }
                oos.writeObject(selected);
                oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            repeatOffenderMonitoringTableView.refresh();
            enforcementActionComboBox.setValue(null);
            escalationJustificationTextArea.clear();
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ComplaintInvestigationOfficerDashboard.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

}