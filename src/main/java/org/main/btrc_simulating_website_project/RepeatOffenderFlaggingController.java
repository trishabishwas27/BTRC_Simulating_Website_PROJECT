package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class RepeatOffenderFlaggingController {

    @FXML
    private TableView<Object> repeatOffenderMonitoringTableView;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> offenseCountTableColumn;
    @FXML
    private TableColumn<Object, String> thresholdStatusTableColumn;
    @FXML
    private TableView<Object> offenseHistoryTableView;
    @FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @FXML
    private TableColumn<Object, String> warningIdTableColumn;
    @FXML
    private TableColumn<Object, String> serviceCategoryTableColumn;
    @FXML
    private ComboBox<String> enforcementActionComboBox;
    @FXML
    private TextArea escalationJustificationTextArea;

    @FXML
    public void initialize() {
        enforcementActionComboBox.getItems().addAll("Financial Penalty Review", "Special Audit", "License Show-Cause");
        repeatOffenderMonitoringTableView.getItems().setAll(BinFileHandler.loadAll("RepeatOffenderFlag.bin"));
    }

    @FXML
    public void inspectOffenseHistoryButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void flagAsRepeatOffenderButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void submitFlagButtonOnAction(ActionEvent actionEvent) {
        RepeatOffenderFlag selected = (RepeatOffenderFlag) repeatOffenderMonitoringTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setThresholdStatus("Flagged - Escalated");
            selected.setEnforcementAction(enforcementActionComboBox.getValue());
            selected.setEscalationJustification(escalationJustificationTextArea.getText());
            BinFileHandler.<RepeatOffenderFlag>upsert("RepeatOffenderFlag.bin", selected,
                    f -> f.getOperator().equals(selected.getOperator()));
            repeatOffenderMonitoringTableView.getItems().setAll(BinFileHandler.loadAll("RepeatOffenderFlag.bin"));
        }
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }
}
