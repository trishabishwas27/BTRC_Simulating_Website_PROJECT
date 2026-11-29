package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class PostIncidentReviewController {

    @FXML
    private TableView<Object> highAndCriticalOutagesTableView;
    @FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> areaTableColumn;
    @FXML
    private TableColumn<Object, String> durationTableColumn;
    @FXML
    private TableColumn<Object, String> rootCauseTableColumn;
    @FXML
    private TableColumn<Object, String> pirStatusTableColumn;
    @FXML
    private Label outageTimelineLabel;
    @FXML
    private Label operatorRootCauseAnalysisLabel;
    @FXML
    private Label preventiveActionPlanLabel;
    @FXML
    private ComboBox<String> reviewStatusComboBox;
    @FXML
    private ComboBox<String> actionAdequacyComboBox;
    @FXML
    private DatePicker followUpDeadlineDatePicker;
    @FXML
    private TextArea auditRemarksTextArea;

    @FXML
    public void initialize() {
        reviewStatusComboBox.getItems().addAll("Approved", "Revision Required");
        actionAdequacyComboBox.getItems().addAll("Adequate", "Partial", "Insufficient");
        highAndCriticalOutagesTableView.getItems().setAll(BinFileHandler.loadAll("Outage.bin"));
    }

    @FXML
    public void openPostIncidentReviewButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void saveReviewButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) highAndCriticalOutagesTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            PostIncidentReview review = new PostIncidentReview(
                    selected.getOutageId(),
                    selected.getOperator(),
                    selected.getRegion(),
                    reviewStatusComboBox.getValue(),
                    actionAdequacyComboBox.getValue(),
                    followUpDeadlineDatePicker.getValue(),
                    auditRemarksTextArea.getText()
            );
            BinFileHandler.save("PostIncidentReview.bin", review);
        }
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }
}
