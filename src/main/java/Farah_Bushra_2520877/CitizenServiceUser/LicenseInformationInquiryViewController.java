
package Farah_Bushra_2520877.CitizenServiceUser;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class LicenseInformationInquiryViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> licenseStatusComboBox;
    @javafx.fxml.FXML
    private DatePicker expiredDateDatePicker;
    @javafx.fxml.FXML
    private TextField licenseNumberTextField;
    @javafx.fxml.FXML
    private ComboBox<String> licenseTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker issueDateDatePicker;
    @javafx.fxml.FXML
    private TextField companyNameTextField;
    @javafx.fxml.FXML
    private Label outputLabel;

    private ArrayList<LicenseInformationInquiry> licenseList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        licenseTypeComboBox.getItems().addAll(
                "Mobile Operator", "ISP", "Broadband"
        );

        licenseStatusComboBox.getItems().addAll(
                "Active", "Expired", "Suspended"
        );

        File f = new File("LicenseRegistry.bin");

        if (f.exists()) {

            try {

                licenseList = loadLicenses();
            }
            catch (IOException e) {

                outputLabel.setText("Unable to load license records.");
            }
        }
        else {

            licenseList.add(new LicenseInformationInquiry(
                    "1001", "Grameenphone",
                    "Mobile Operator",
                    LocalDate.of(2020, 1, 1),
                    LocalDate.of(2030, 1, 1),
                    "Active"
            ));

            licenseList.add(new LicenseInformationInquiry(
                    "1002", "Robi",
                    "Mobile Operator",
                    LocalDate.of(2021, 1, 1),
                    LocalDate.of(2031, 1, 1),
                    "Active"
            ));

            licenseList.add(new LicenseInformationInquiry(
                    "1003", "Banglalink",
                    "Mobile Operator",
                    LocalDate.of(2015, 1, 1),
                    LocalDate.of(2025, 1, 1),
                    "Expired"
            ));
        }
    }

    @javafx.fxml.FXML
    public void ClearOnAction(ActionEvent actionEvent) {

        licenseNumberTextField.clear();
        companyNameTextField.clear();

        licenseTypeComboBox.setValue(null);
        issueDateDatePicker.setValue(null);
        expiredDateDatePicker.setValue(null);
        licenseStatusComboBox.setValue(null);

        outputLabel.setText("");
    }

    @javafx.fxml.FXML
    public void SearchOnAction(ActionEvent actionEvent) {

        String licenseNo = licenseNumberTextField.getText();
        String companyName = companyNameTextField.getText();

        licenseTypeComboBox.setValue(null);
        issueDateDatePicker.setValue(null);
        expiredDateDatePicker.setValue(null);
        licenseStatusComboBox.setValue(null);

        if (licenseNo.isEmpty() && companyName.isEmpty()) {

            outputLabel.setText(
                    "Please enter license number or company name."
            );
            return;
        }

        for (LicenseInformationInquiry license : licenseList) {

            if ((licenseNo.isEmpty()
                    || license.getLicenseNo().equals(licenseNo))
                    &&
                    (companyName.isEmpty()
                            || license.getCompanyName().equals(companyName))) {

                licenseNumberTextField.setText(
                        license.getLicenseNo()
                );

                companyNameTextField.setText(
                        license.getCompanyName()
                );

                licenseTypeComboBox.setValue(
                        license.getLicenseType()
                );

                issueDateDatePicker.setValue(
                        license.getIssueDate()
                );

                expiredDateDatePicker.setValue(
                        license.getExpiryDate()
                );

                licenseStatusComboBox.setValue(
                        license.getLicenseStatus()
                );

                outputLabel.setText(
                        "License Information Found."
                );

                return;
            }
        }

        outputLabel.setText(
                "No matching license information found."
        );
    }

    public ArrayList<LicenseInformationInquiry> loadLicenses()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        LicenseInformationInquiry license;

        ArrayList<LicenseInformationInquiry> licenseRecords =
                new ArrayList<>();

        f = new File("LicenseRegistry.bin");

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                license = (LicenseInformationInquiry) ois.readObject();

                licenseRecords.add(license);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return licenseRecords;
    }

    @javafx.fxml.FXML
    public void BackToDashboardOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/CitizenServiceUserView.fxml",
                    "Citizen Service User Dashboard"
            );
        }
        catch (IOException e) {

            outputLabel.setText("Unable to open dashboard.");
        }
    }
}