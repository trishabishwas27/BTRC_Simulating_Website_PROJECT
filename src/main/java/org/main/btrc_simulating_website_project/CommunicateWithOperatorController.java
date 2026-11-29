package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;

public class CommunicateWithOperatorController {

    @FXML
    private TableView<Object> communicationThreadTableView;
    @FXML
    private TableColumn<Object, String> dateTableColumn;
    @FXML
    private TableColumn<Object, String> typeTableColumn;
    @FXML
    private TableColumn<Object, String> subjectTableColumn;
    @FXML
    private TableColumn<Object, String> statusTableColumn;
    @FXML
    private TableColumn<Object, String> deadlineTableColumn;
    @FXML
    private Label ticketIdLabel;
    @FXML
    private Label operatorNameLabel;
    @FXML
    private ComboBox<String> communicationTypeComboBox;
    @FXML
    private DatePicker responseDeadlineDatePicker;
    @FXML
    private TextField subjectTextField;
    @FXML
    private TextField attachmentsTextField;
    @FXML
    private TextArea messageTextArea;

    @FXML
    public void initialize() {
        communicationTypeComboBox.getItems().addAll("Information Request", "Response Demand", "Clarification", "Reminder");
        communicationThreadTableView.getItems().setAll(BinFileHandler.loadAll("Communication.bin"));
    }

    @FXML
    public void markReviewedButtonOnAction(ActionEvent actionEvent) {
        Communication selected = (Communication) communicationThreadTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            BinFileHandler.<Communication>updateWhere("Communication.bin",
                    c -> c.getTicketId().equals(selected.getTicketId()) && c.getSubject().equals(selected.getSubject()),
                    c -> c.setStatus("Reviewed"));
            communicationThreadTableView.getItems().setAll(BinFileHandler.loadAll("Communication.bin"));
        }
    }

    @FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void sendCommunicationButtonOnAction(ActionEvent actionEvent) {
        Communication record = new Communication(
                ticketIdLabel.getText(),
                operatorNameLabel.getText(),
                communicationTypeComboBox.getValue(),
                subjectTextField.getText(),
                messageTextArea.getText(),
                attachmentsTextField.getText(),
                LocalDate.now(),
                responseDeadlineDatePicker.getValue(),
                "Sent"
        );
        BinFileHandler.save("Communication.bin", record);
        communicationThreadTableView.getItems().setAll(BinFileHandler.loadAll("Communication.bin"));
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }
}
