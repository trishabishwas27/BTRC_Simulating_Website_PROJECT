package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;

public class WarningIssuanceController
{
    @javafx.fxml.FXML
    private TableView<Object> casesFlaggedForWarningTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> violationCategoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> statusTableColumn;
    @javafx.fxml.FXML
    private Label ticketIdLabel;
    @javafx.fxml.FXML
    private Label operatorNameLabel;
    @javafx.fxml.FXML
    private Label violationCategoryLabel;
    @javafx.fxml.FXML
    private Label investigationSummaryLabel;
    @javafx.fxml.FXML
    private ComboBox<String> regulationClauseComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> warningSeverityComboBox;
    @javafx.fxml.FXML
    private DatePicker complianceDeadlineDatePicker;
    @javafx.fxml.FXML
    private TextArea correctiveDirectiveTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        warningSeverityComboBox.getItems().addAll("Level 1 - Advisory", "Level 2 - Formal", "Level 3 - Final");
    }

    @javafx.fxml.FXML
    public void draftWarningRecordButtonOnAction(ActionEvent actionEvent) {
        Complaint selected = (Complaint) casesFlaggedForWarningTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            ticketIdLabel.setText(selected.getTicketId());
            operatorNameLabel.setText(selected.getOperator());
            violationCategoryLabel.setText(selected.getCategory());

            File f = new File("Investigation.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Investigation inv = (Investigation) ois.readObject();
                    if (inv.getTicketId().equals(selected.getTicketId())) {
                        investigationSummaryLabel.setText(inv.getFindings());
                    }
                }
            } catch (Exception e) {

            }
        }
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        regulationClauseComboBox.setValue(null);
        warningSeverityComboBox.setValue(null);
        complianceDeadlineDatePicker.setValue(null);
        correctiveDirectiveTextArea.clear();
    }

    @javafx.fxml.FXML
    public void issueOfficialWarningButtonOnAction(ActionEvent actionEvent) {
        WarningRecord warning = new WarningRecord(
                ticketIdLabel.getText(),
                operatorNameLabel.getText(),
                violationCategoryLabel.getText(),
                regulationClauseComboBox.getValue(),
                warningSeverityComboBox.getValue(),
                complianceDeadlineDatePicker.getValue(),
                correctiveDirectiveTextArea.getText(),
                "Warning Issued"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("WarningRecord.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(warning);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        regulationClauseComboBox.setValue(null);
        warningSeverityComboBox.setValue(null);
        complianceDeadlineDatePicker.setValue(null);
        correctiveDirectiveTextArea.clear();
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