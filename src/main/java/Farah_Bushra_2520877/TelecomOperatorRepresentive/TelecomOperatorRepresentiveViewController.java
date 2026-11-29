
package Farah_Bushra_2520877.TelecomOperatorRepresentive;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;

import java.io.IOException;

public class TelecomOperatorRepresentiveViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void QoSSelfAuditSubmissionOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/QoSSelfAuditSubmissionView.fxml",
                    "QoS Self-Audit Submission"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void TariffPlanSubmissionOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/TariffPlanSubmissionView.fxml",
                    "Tariff Plan Submission"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void SubmitLicenseApplicationOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/SubmitLiscenseApplicationView.fxml",
                    "Submit License Application"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void SignoutOnAction(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void RegulatoryFeePaymentRecordOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/RegulatoryFeePaymentRecordView.fxml",
                    "Regulatory Fee Payment Record"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void SubmitNetworkExpansionNotificationOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/SubmitNetworkExpansionNotificationView.fxml",
                    "Submit Network Expansion Notification"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void CustomerDataProtectionFilingOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/CustomerDataProtectionFilingView.fxml",
                    "Customer Data Protection Filing"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void SpectrumRequestSubmissionOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/SpectrumRequestSubmissionView.fxml",
                    "Spectrum Request Submission"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void RegulatorySelfReportingOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/TelecomOperatorRepresentativeView/RegulatorySelfReportingView.fxml",
                    "Regulatory Self-Reporting"
            );
        }
        catch (IOException e) {

        }
    }
}