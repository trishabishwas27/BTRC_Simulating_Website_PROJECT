package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class OperatorMediationController {

    @FXML
    private TableView<Object> casesMarkedForMediationTableView;
    @FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> categoryTableColumn;
    @FXML
    private TableColumn<Object, String> disputedAmountTableColumn;
    @FXML
    private Label ticketIdLabel;
    @FXML
    private Label citizenNameLabel;
    @FXML
    private Label operatorLabel;
    @FXML
    private ComboBox<String> mediationOutcomeComboBox;
    @FXML
    private ComboBox<String> settlementTypeComboBox;
    @FXML
    private TextField compensationAmountTextField;
    @FXML
    private DatePicker complianceDueDateDatePicker;
    @FXML
    private TextArea settlementTermsTextArea;

    @FXML
    public void initialize() {
        mediationOutcomeComboBox.getItems().addAll("Mutual Agreement", "Operator Compensation Ordered", "Unresolved");
        settlementTypeComboBox.getItems().addAll("Bill Adjustment", "Cash/Mobile Wallet Refund", "Bonus Data/Minutes", "None");
        casesMarkedForMediationTableView.getItems().setAll(BinFileHandler.loadAll("Complaint.bin"));
    }

    @FXML
    public void recordMediationButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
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
        BinFileHandler.save("MediationRecord.bin", record);
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }
}
