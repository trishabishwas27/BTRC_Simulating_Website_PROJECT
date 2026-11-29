package Farah_Bushra_2520877.TelecomOperatorRepresentive;

import Farah_Bushra_2520877.Helper;
import Farah_Bushra_2520877.CitizenServiceUser.AppendableObjectOutputStream;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.*;
import java.time.LocalDate;

public class QoSSelfAuditSubmissionViewController
{
    @javafx.fxml.FXML
    private TextField auditAreaTextField;
    @javafx.fxml.FXML
    private TextArea correctiveActionTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> serviceTypeComboBox;
    @javafx.fxml.FXML
    private TextArea auditFindlingsTextArea;
    @javafx.fxml.FXML
    private TextField operatorNameTextField;
    @javafx.fxml.FXML
    private TextField callSuccessRateTextField;
    @javafx.fxml.FXML
    private ComboBox<String> TechnologyComboBox;
    @javafx.fxml.FXML
    private TextField averageDataSpeedTextField;
    @javafx.fxml.FXML
    private DatePicker auditEndDatePicker;
    @javafx.fxml.FXML
    private TextField callDropRateTextField;
    @javafx.fxml.FXML
    private DatePicker auditStartDatePicker;
    @javafx.fxml.FXML
    private DatePicker submissionDatePicker;
    @javafx.fxml.FXML
    private TextField averageLatencyTextField;
    @javafx.fxml.FXML
    private TextField outputLabel;

    @javafx.fxml.FXML
    public void initialize() {

        serviceTypeComboBox.getItems().addAll(
                "Voice Call",
                "SMS",
                "Internet",
                "Combined Service"
        );

        TechnologyComboBox.getItems().addAll(
                "2G", "3G", "4G", "5G"
        );
    }

    @javafx.fxml.FXML
    public void ClearOnAction(ActionEvent actionEvent) {

        operatorNameTextField.clear();
        serviceTypeComboBox.setValue(null);
        TechnologyComboBox.setValue(null);
        auditAreaTextField.clear();

        auditStartDatePicker.setValue(null);
        auditEndDatePicker.setValue(null);

        callSuccessRateTextField.clear();
        callDropRateTextField.clear();
        averageDataSpeedTextField.clear();
        averageLatencyTextField.clear();

        auditFindlingsTextArea.clear();
        correctiveActionTextArea.clear();

        submissionDatePicker.setValue(null);
        outputLabel.clear();
    }

    @javafx.fxml.FXML
    public void SubmitSelfAuditOnAction(ActionEvent actionEvent) {

        String operatorName = operatorNameTextField.getText();
        String serviceType = serviceTypeComboBox.getValue();
        String technology = TechnologyComboBox.getValue();
        String auditArea = auditAreaTextField.getText();

        LocalDate auditStartDate = auditStartDatePicker.getValue();
        LocalDate auditEndDate = auditEndDatePicker.getValue();

        String successRate = callSuccessRateTextField.getText();
        String dropRate = callDropRateTextField.getText();
        String dataSpeed = averageDataSpeedTextField.getText();
        String latency = averageLatencyTextField.getText();

        String auditFindings = auditFindlingsTextArea.getText();
        String correctiveAction = correctiveActionTextArea.getText();

        LocalDate submissionDate = submissionDatePicker.getValue();

        if (operatorName.isEmpty()
                || serviceType == null
                || technology == null
                || auditArea.isEmpty()
                || auditStartDate == null
                || auditEndDate == null
                || successRate.isEmpty()
                || dropRate.isEmpty()
                || dataSpeed.isEmpty()
                || latency.isEmpty()
                || auditFindings.isEmpty()
                || correctiveAction.isEmpty()
                || submissionDate == null) {

            outputLabel.setText(
                    "Please complete all required information."
            );
            return;
        }

        float callSetupSuccessRate;
        float callDropRate;
        float averageDataSpeed;
        float averageLatency;

        try {

            callSetupSuccessRate = Float.parseFloat(successRate);
            callDropRate = Float.parseFloat(dropRate);
            averageDataSpeed = Float.parseFloat(dataSpeed);
            averageLatency = Float.parseFloat(latency);
        }
        catch (Exception e) {

            outputLabel.setText("Please enter valid numeric values.");
            return;
        }

        if (!(callSetupSuccessRate >= 0
                && callSetupSuccessRate <= 100
                && callDropRate >= 0
                && callDropRate <= 100)) {

            outputLabel.setText(
                    "Percentage must be between 0 and 100."
            );
            return;
        }

        if (!(averageDataSpeed >= 0
                && averageLatency >= 0)) {

            outputLabel.setText(
                    "Data speed and latency cannot be negative."
            );
            return;
        }

        RegulatorySubmission audit =
                new QoSSelfAuditSubmission(
                        operatorName,
                        serviceType,
                        technology,
                        auditArea,
                        auditStartDate,
                        auditEndDate,
                        callSetupSuccessRate,
                        callDropRate,
                        averageDataSpeed,
                        averageLatency,
                        auditFindings,
                        correctiveAction,
                        submissionDate
                );

        try {

            File f;
            FileOutputStream fos;
            ObjectOutputStream oos;

            f = new File("QoSSelfAuditSubmission.bin");

            if (f.exists()) {

                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {

                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(audit);
            oos.close();

            outputLabel.setText(
                    audit.getReportType() + " Submitted Successfully."
            );
        }
        catch (Exception e) {

            outputLabel.setText(
                    "QoS Self-Audit Submission Failed."
            );
        }
    }

    @javafx.fxml.FXML
    public void BackToDashboardOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/TelecomOperatorRepresentiveView.fxml",
                    "Telecom Operator Representative Dashboard"
            );
        }
        catch (IOException e) {

            outputLabel.setText("Unable to open dashboard.");
        }
    }
}