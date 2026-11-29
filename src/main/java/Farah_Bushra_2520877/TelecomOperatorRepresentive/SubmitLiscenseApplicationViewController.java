
package Farah_Bushra_2520877.TelecomOperatorRepresentive;

import Farah_Bushra_2520877.Helper;
import Farah_Bushra_2520877.CitizenServiceUser.AppendableObjectOutputStream;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class SubmitLiscenseApplicationViewController
{
    @javafx.fxml.FXML
    private DatePicker applicationDateDatePicker;
    @javafx.fxml.FXML
    private TextField contactInformationTextField;
    @javafx.fxml.FXML
    private TextField applicationIdTextField;
    @javafx.fxml.FXML
    private TextField registrationNumberTextField;
    @javafx.fxml.FXML
    private ComboBox<String> liscenseTypeComboBox;
    @javafx.fxml.FXML
    private TextField companyNameTextField;
    @javafx.fxml.FXML
    private TextArea reasonForApplyingTextArea;
    @javafx.fxml.FXML
    private TextField applicationStatusTextFIeld;
    @javafx.fxml.FXML
    private TextField outputLabelTextField;

    private ArrayList<SubmitLiscenseApplication> applicationList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        liscenseTypeComboBox.getItems().addAll(
                "Mobile Operator", "ISP", "Other"
        );

        applicationIdTextField.setText("Not Generated");
        applicationStatusTextFIeld.setText("Not Submitted");

        try {

            applicationList = loadApplications();
        }
        catch (IOException e) {

            outputLabelTextField.setText(
                    "Unable to load previous applications."
            );
        }
    }

    @javafx.fxml.FXML
    public void SubmitApplicationOnAction(ActionEvent actionEvent) {

        String companyName = companyNameTextField.getText();

        String registrationNumber =
                registrationNumberTextField.getText();

        String contactInformation =
                contactInformationTextField.getText();

        String licenseType = liscenseTypeComboBox.getValue();

        String reasonForApplying =
                reasonForApplyingTextArea.getText();

        LocalDate applicationDate =
                applicationDateDatePicker.getValue();

        if (companyName.isEmpty()
                || registrationNumber.isEmpty()
                || contactInformation.isEmpty()
                || licenseType == null
                || reasonForApplying.isEmpty()
                || applicationDate == null) {

            Alert a = new Alert(Alert.AlertType.ERROR);

            a.setTitle("Invalid Application");

            a.setContentText(
                    "Please complete all required information."
            );

            a.showAndWait();
            return;
        }

        if (applicationDate.isAfter(LocalDate.now())) {

            Alert a = new Alert(Alert.AlertType.ERROR);

            a.setTitle("Invalid Application Date");

            a.setContentText(
                    "Application date cannot be in the future."
            );

            a.showAndWait();
            return;
        }

        if (!((companyName.equals("Grameenphone")
                && registrationNumber.equals("REG-1001"))
                ||
                (companyName.equals("Robi")
                        && registrationNumber.equals("REG-1002")))) {

            Alert a = new Alert(Alert.AlertType.ERROR);

            a.setTitle("Registration Verification");

            a.setContentText(
                    "Company name and registration number do not match."
            );

            a.showAndWait();
            return;
        }

        try {

            applicationList = loadApplications();
        }
        catch (IOException e) {

            outputLabelTextField.setText(
                    "Unable to load previous applications."
            );
            return;
        }

        String applicationId =
                "" + (applicationList.size() + 1);

        SubmitLiscenseApplication newApplication =
                new SubmitLiscenseApplication(
                        companyName,
                        registrationNumber,
                        contactInformation,
                        licenseType,
                        reasonForApplying,
                        applicationDate,
                        applicationId,
                        "Pending"
                );

        try {

            File f;
            FileOutputStream fos;
            ObjectOutputStream oos;

            f = new File("LicenseApplication.bin");

            if (f.exists()) {

                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {

                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(newApplication);
            oos.close();

            applicationList.add(newApplication);

            applicationIdTextField.setText(applicationId);
            applicationStatusTextFIeld.setText("Pending");

            outputLabelTextField.setText(
                    "Application Submitted Successfully! Application ID: "
                            + applicationId
            );
        }
        catch (Exception e) {

            outputLabelTextField.setText(
                    "License Application Submission Failed."
            );
        }
    }

    public ArrayList<SubmitLiscenseApplication> loadApplications()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        SubmitLiscenseApplication application;

        ArrayList<SubmitLiscenseApplication> records =
                new ArrayList<>();

        f = new File("LicenseApplication.bin");

        if (!f.exists()) {

            return records;
        }

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                application =
                        (SubmitLiscenseApplication) ois.readObject();

                records.add(application);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return records;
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

            outputLabelTextField.setText(
                    "Unable to open dashboard."
            );
        }
    }
}