
package Farah_Bushra_2520877.CitizenServiceUser;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;
import java.io.IOException;

public class CitizenServiceUserViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void ServiceFeedbackSubmissionOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/ServiceFeedbackSubmissionView.fxml",
                    "Service Feedback Submission"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void VerifyRegisteredSimInformationOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/VerifyRegisteredSIMInformationView.fxml",
                    "Verify Registered SIM Information"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void CallDropReportingOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/CallDropReportingView.fxml",
                    "Call Drop Reporting"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void LicenseInformationInquiryOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/LicenseInformationInquiry.View.fxml",
                    "License Information Inquiry"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void RegisterAComplaintOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/RegisterAComplaintView.fxml",
                    "Register a Complaint"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void ServiceOutageReportingOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/ServiceOutageReportingView.fxml",
                    "Service Outage Reporting"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void DeviceIMEIVerificationOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/DeviceIMEIVerficationView.fxml",
                    "Device IMEI Verification"
            );
        }
        catch (IOException e) {

        }
    }

    @javafx.fxml.FXML
    public void SignOutOnAction(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void ServiceQualityInquiryOnAction(ActionEvent actionEvent) {

        try {
            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/ServiceQualityInquiryView.fxml",
                    "Service Quality Inquiry"
            );
        }
        catch (IOException e) {

        }
    }
}