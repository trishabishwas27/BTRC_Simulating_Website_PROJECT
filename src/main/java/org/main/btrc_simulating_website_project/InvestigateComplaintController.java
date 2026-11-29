package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class InvestigateComplaintController {

    @FXML
    private Label ticketIdLabel;
    @FXML
    private Label citizenNameLabel;
    @FXML
    private Label operatorLabel;
    @FXML
    private Label categoryLabel;
    @FXML
    private TextArea findingsTextArea;
    @FXML
    private CheckBox callLogsCheckBox;
    @FXML
    private CheckBox billsCheckBox;
    @FXML
    private CheckBox networkDataCheckBox;
    @FXML
    private CheckBox operatorRecordsCheckBox;
    @FXML
    private CheckBox citizenAttachmentsCheckBox;
    @FXML
    private ComboBox<String> determinationComboBox;
    @FXML
    private ComboBox<String> recommendedActionComboBox;
    @FXML
    private TextField attachmentsTextField;

    @FXML
    public void initialize() {
        determinationComboBox.getItems().addAll("Operator at Fault", "Not at Fault", "Inconclusive");
        recommendedActionComboBox.getItems().addAll("Issue Warning", "Mediation", "Refer for Field Inspection", "No Action");
    }


    public void receiveValFromOutside(Complaint c) {

        ticketIdLabel.setText(String.valueOf(c.getTicketId()));
        citizenNameLabel.setText(c.getCitizenName());
        operatorLabel.setText(c.getOperator());
        categoryLabel.setText(c.getCategory());
    }

    @FXML
    public void viewNetworkOutageDataButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void saveDraftButtonOnAction(ActionEvent actionEvent) {
        saveInvestigation("InvestigationDraft.bin");
    }

    @FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void submitFindingsButtonOnAction(ActionEvent actionEvent) {
        saveInvestigation("Investigation.bin");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }


    private void saveInvestigation(String fileName) {
        String evidence = "";
        if (callLogsCheckBox.isSelected()) evidence += "Call Logs, ";
        if (billsCheckBox.isSelected()) evidence += "Bills, ";
        if (networkDataCheckBox.isSelected()) evidence += "Network Data, ";
        if (operatorRecordsCheckBox.isSelected()) evidence += "Operator Records, ";
        if (citizenAttachmentsCheckBox.isSelected()) evidence += "Citizen Attachments, ";

        Investigation inv = new Investigation(
                ticketIdLabel.getText(),
                findingsTextArea.getText(),
                evidence,
                determinationComboBox.getValue(),
                recommendedActionComboBox.getValue(),
                attachmentsTextField.getText());
        BinFileHandler.save(fileName, inv);
    }
}
