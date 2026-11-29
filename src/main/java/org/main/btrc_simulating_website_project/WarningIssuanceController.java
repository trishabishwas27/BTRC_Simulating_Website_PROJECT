package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class WarningIssuanceController {

    @FXML
    private TableView<Object> casesFlaggedForWarningTableView;
    @FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> violationCategoryTableColumn;
    @FXML
    private TableColumn<Object, String> statusTableColumn;
    @FXML
    private Label ticketIdLabel;
    @FXML
    private Label operatorNameLabel;
    @FXML
    private Label violationCategoryLabel;
    @FXML
    private Label investigationSummaryLabel;
    @FXML
    private ComboBox<String> regulationClauseComboBox;
    @FXML
    private ComboBox<String> warningSeverityComboBox;
    @FXML
    private DatePicker complianceDeadlineDatePicker;
    @FXML
    private TextArea correctiveDirectiveTextArea;

    @FXML
    public void initialize() {
        warningSeverityComboBox.getItems().addAll("Level 1 - Advisory", "Level 2 - Formal", "Level 3 - Final");
        casesFlaggedForWarningTableView.getItems().setAll(BinFileHandler.loadAll("Complaint.bin"));
    }

    @FXML
    public void draftWarningRecordButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void issueOfficialWarningButtonOnAction(ActionEvent actionEvent) {
        WarningRecord record = new WarningRecord(
                ticketIdLabel.getText(),
                operatorNameLabel.getText(),
                violationCategoryLabel.getText(),
                regulationClauseComboBox.getValue(),
                warningSeverityComboBox.getValue(),
                complianceDeadlineDatePicker.getValue(),
                correctiveDirectiveTextArea.getText(),
                "Warning Issued"
        );
        BinFileHandler.save("WarningRecord.bin", record);
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }
}
