package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ComplaintTicketClosureController {

    @FXML
    private TableView<Object> concludedCasesTableView;
    @FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> statusTableColumn;
    @FXML
    private Label ticketIdLabel;
    @FXML
    private Label finalDeterminationLabel;
    @FXML
    private Label investigationSummaryLabel;
    @FXML
    private ComboBox<String> closureCategoryComboBox;
    @FXML
    private TextArea closingRemarksTextArea;
    @FXML
    private CheckBox sendCitizenNotificationCheckBox;

    @FXML
    public void initialize() {
        closureCategoryComboBox.getItems().addAll("Resolved in Citizen Favor", "Operator Cleared", "Withdrawn", "Inconclusive");
        concludedCasesTableView.getItems().setAll(BinFileHandler.loadAll("Complaint.bin"));
    }

    @FXML
    public void proceedToClosureButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void closeTicketButtonOnAction(ActionEvent actionEvent) {
        String targetTicketId = ticketIdLabel.getText();
        BinFileHandler.<Complaint>updateWhere("Complaint.bin",
                c -> c.getTicketId().equals(targetTicketId),
                c -> c.setStatus("Closed"));
        concludedCasesTableView.getItems().setAll(BinFileHandler.loadAll("Complaint.bin"));
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }
}
