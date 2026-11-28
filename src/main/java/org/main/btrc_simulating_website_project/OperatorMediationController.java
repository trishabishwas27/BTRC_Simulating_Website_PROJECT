package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;

public class OperatorMediationController
{
    @javafx.fxml.FXML
    private TableView<Object> casesMarkedForMediationTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> disputedAmountTableColumn;
    @javafx.fxml.FXML
    private Label ticketIdLabel;
    @javafx.fxml.FXML
    private Label citizenNameLabel;
    @javafx.fxml.FXML
    private Label operatorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> mediationOutcomeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> settlementTypeComboBox;
    @javafx.fxml.FXML
    private TextField compensationAmountTextField;
    @javafx.fxml.FXML
    private DatePicker complianceDueDateDatePicker;
    @javafx.fxml.FXML
    private TextArea settlementTermsTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        mediationOutcomeComboBox.getItems().addAll("Mutual Agreement", "Operator Compensation Ordered", "Unresolved");
        settlementTypeComboBox.getItems().addAll("Bill Adjustment", "Cash/Mobile Wallet Refund", "Bonus Data/Minutes", "None");
    }

    @javafx.fxml.FXML
    public void recordMediationButtonOnAction(ActionEvent actionEvent) {
        Complaint selected = (Complaint) casesMarkedForMediationTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            ticketIdLabel.setText(selected.getTicketId());
            citizenNameLabel.setText(selected.getCitizenName());
            operatorLabel.setText(selected.getOperator());
        }
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        mediationOutcomeComboBox.setValue(null);
        settlementTypeComboBox.setValue(null);
        compensationAmountTextField.clear();
        complianceDueDateDatePicker.setValue(null);
        settlementTermsTextArea.clear();
    }

    @javafx.fxml.FXML
    public void saveSettlementRecordButtonOnAction(ActionEvent actionEvent) {
        MediationRecord record = new MediationRecord(
                ticketIdLabel.getText(),
                citizenNameLabel.getText(),
                operatorLabel.getText(),
                mediationOutcomeComboBox.getValue(),
                settlementTypeComboBox.getValue(),
                compensationAmountTextField.getText(),
                complianceDueDateDatePicker.getValue(),
                settlementTermsTextArea.getText()
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("MediationRecord.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(record);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        mediationOutcomeComboBox.setValue(null);
        settlementTypeComboBox.setValue(null);
        compensationAmountTextField.clear();
        complianceDueDateDatePicker.setValue(null);
        settlementTermsTextArea.clear();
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