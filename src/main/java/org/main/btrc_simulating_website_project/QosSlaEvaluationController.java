package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class QosSlaEvaluationController {

    @FXML
    private TableView<Object> outagesExceedingThresholdTableView;
    @FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> areaTableColumn;
    @FXML
    private TableColumn<Object, String> severityTableColumn;
    @FXML
    private TableColumn<Object, String> actualDurationTableColumn;
    @FXML
    private TableColumn<Object, String> permittedThresholdTableColumn;
    @FXML
    private Label outageIdLabel;
    @FXML
    private Label operatorLabel;
    @FXML
    private Label excessDowntimeLabel;
    @FXML
    private Label causeCategoryLabel;
    @FXML
    private ComboBox<String> exemptionCheckComboBox;
    @FXML
    private ComboBox<String> slaVerdictComboBox;
    @FXML
    private TextArea evaluationRemarksTextArea;

    @FXML
    public void initialize() {
        exemptionCheckComboBox.getItems().addAll("Force Majeure / Natural Disaster", "Operator Responsibility");
        slaVerdictComboBox.getItems().addAll("SLA Breach Confirmed", "Exempted - Force Majeure", "Within Grace Margin");
        outagesExceedingThresholdTableView.getItems().setAll(BinFileHandler.loadAll("Outage.bin"));
    }

    @FXML
    public void evaluateSlaButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void recordSlaEvaluationButtonOnAction(ActionEvent actionEvent) {
        QosSlaEvaluation record = new QosSlaEvaluation(
                outageIdLabel.getText(),
                operatorLabel.getText(),
                excessDowntimeLabel.getText(),
                causeCategoryLabel.getText(),
                exemptionCheckComboBox.getValue(),
                slaVerdictComboBox.getValue(),
                evaluationRemarksTextArea.getText()
        );
        BinFileHandler.save("QosSlaEvaluation.bin", record);
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }
}
