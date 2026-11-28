package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;

public class QosSlaEvaluationController
{
    @javafx.fxml.FXML
    private TableView<Object> outagesExceedingThresholdTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> areaTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> severityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> actualDurationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> permittedThresholdTableColumn;
    @javafx.fxml.FXML
    private Label outageIdLabel;
    @javafx.fxml.FXML
    private Label operatorLabel;
    @javafx.fxml.FXML
    private Label excessDowntimeLabel;
    @javafx.fxml.FXML
    private Label causeCategoryLabel;
    @javafx.fxml.FXML
    private ComboBox<String> exemptionCheckComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> slaVerdictComboBox;
    @javafx.fxml.FXML
    private TextArea evaluationRemarksTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        exemptionCheckComboBox.getItems().addAll("Force Majeure / Natural Disaster", "Operator Responsibility");
        slaVerdictComboBox.getItems().addAll("SLA Breach Confirmed", "Exempted - Force Majeure", "Within Grace Margin");
    }

    @javafx.fxml.FXML
    public void evaluateSlaButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) outagesExceedingThresholdTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            outageIdLabel.setText(String.valueOf(selected.getOutageId()));
            operatorLabel.setText(selected.getOperator());
            excessDowntimeLabel.setText("2 Hours");
            causeCategoryLabel.setText(selected.getSeverity());
        }
    }

    @javafx.fxml.FXML
    public void recordSlaEvaluationButtonOnAction(ActionEvent actionEvent) {
        QosSlaEvaluation evaluation = new QosSlaEvaluation(
                outageIdLabel.getText(),
                operatorLabel.getText(),
                excessDowntimeLabel.getText(),
                causeCategoryLabel.getText(),
                exemptionCheckComboBox.getValue(),
                slaVerdictComboBox.getValue(),
                evaluationRemarksTextArea.getText()
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("QosSlaEvaluation.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(evaluation);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        exemptionCheckComboBox.setValue(null);
        slaVerdictComboBox.setValue(null);
        evaluationRemarksTextArea.clear();
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ServiceDisruptionOfficerDashboard.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

}