package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ReopenClosedCaseController {

    @FXML
    private TextField ticketIdTextField;
    @FXML
    private TextField citizenNameTextField;
    @FXML
    private DatePicker closureDateDatePicker;
    @FXML
    private TableView<Object> closedCasesTableView;
    @FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @FXML
    private TableColumn<Object, String> closureDateTableColumn;
    @FXML
    private TableColumn<Object, String> previousDeterminationTableColumn;
    @FXML
    private TableColumn<Object, String> closingRemarksTableColumn;
    @FXML
    private ComboBox<String> reopenReasonComboBox;
    @FXML
    private TextField appealDocumentsTextField;
    @FXML
    private TextArea justificationNotesTextArea;

    @FXML
    public void initialize() {
        reopenReasonComboBox.getItems().addAll("New Citizen Evidence", "Operator Non-Compliance with Settlement", "Procedural Error");
        closedCasesTableView.getItems().setAll(BinFileHandler.<Complaint>loadAll("Complaint.bin").stream()
                .filter(c -> "Closed".equalsIgnoreCase(c.getStatus())).toList());
    }

    @FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void reopenCaseButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void confirmReopenButtonOnAction(ActionEvent actionEvent) {
        Complaint selected = (Complaint) closedCasesTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            BinFileHandler.<Complaint>updateWhere("Complaint.bin",
                    c -> c.getTicketId().equals(selected.getTicketId()),
                    c -> c.setStatus("Reopened"));
            closedCasesTableView.getItems().setAll(BinFileHandler.<Complaint>loadAll("Complaint.bin").stream()
                    .filter(c -> "Closed".equalsIgnoreCase(c.getStatus())).toList());
        }
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }
}
