package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class RestorationVerificationController {

    @FXML
    private TableView<Object> restoredOutagesTableView;
    @FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> areaTableColumn;
    @FXML
    private TableColumn<Object, String> restorationTimeTableColumn;
    @FXML
    private TableColumn<Object, String> durationTableColumn;
    @FXML
    private TableColumn<Object, String> newComplaintsTableColumn;
    @FXML
    private Label verificationSummaryLabel;
    @FXML
    private ComboBox<String> verificationOutcomeComboBox;
    @FXML
    private TextField finalRootCauseTextField;
    @FXML
    private TextArea verificationNotesTextArea;

    @FXML
    public void initialize() {
        verificationOutcomeComboBox.getItems().addAll("Verified Restored - Close Outage", "Service Still Degraded - Reopen Outage");
        restoredOutagesTableView.getItems().setAll(BinFileHandler.loadAll("Outage.bin"));
    }

    @FXML
    public void verifyCloseButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void confirmVerificationButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) restoredOutagesTableView.getSelectionModel().getSelectedItem();
        String outcome = verificationOutcomeComboBox.getValue();
        if (selected != null && outcome != null) {
            String updatedStatus = outcome.equals("Verified Restored - Close Outage") ? "Closed" : "Reopened";
            BinFileHandler.<ServiceDisruption>updateWhere("Outage.bin",
                    sd -> sd.getOutageId() == selected.getOutageId(),
                    sd -> sd.setStatus(updatedStatus));
            restoredOutagesTableView.getItems().setAll(BinFileHandler.loadAll("Outage.bin"));
        }
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }
}
