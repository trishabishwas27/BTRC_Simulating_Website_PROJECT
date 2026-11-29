
package Farah_Bushra_2520877.CitizenServiceUser;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.ArrayList;

public class ServiceQualityInquiryViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> serviceTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> operatorNameComboBox;
    @javafx.fxml.FXML
    private TextField serviceRemarksTextField;
    @javafx.fxml.FXML
    private TextField locationTextField;
    @javafx.fxml.FXML
    private TextField qualityStatusTextField;
    @javafx.fxml.FXML
    private TextField outputLabel;

    private ArrayList<ServiceQualityInquiry> qualityList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        operatorNameComboBox.getItems().addAll(
                "Banglalink", "Grameenphone", "Robi",
                "Airtel", "Teletalk"
        );

        serviceTypeComboBox.getItems().addAll(
                "Internet", "Voice Call", "SMS"
        );

        File f = new File("ServiceQuality.bin");

        if (f.exists()) {

            try {

                qualityList = loadServiceQuality();
            }
            catch (IOException e) {

                outputLabel.setText("Unable to load service quality records.");
            }
        }
        else {

            qualityList.add(new ServiceQualityInquiry(
                    "Grameenphone", "Internet",
                    "Uttara", "Good",
                    "Stable internet connection."
            ));

            qualityList.add(new ServiceQualityInquiry(
                    "Robi", "Voice Call",
                    "Mirpur", "Average",
                    "Occasional call interruptions."
            ));

            qualityList.add(new ServiceQualityInquiry(
                    "Banglalink", "Internet",
                    "Dhanmondi", "Poor",
                    "Slow internet speed."
            ));

            qualityList.add(new ServiceQualityInquiry(
                    "Teletalk", "SMS",
                    "Uttara", "Good",
                    "SMS service is working properly."
            ));
        }
    }

    @javafx.fxml.FXML
    public void ClearOnAction(ActionEvent actionEvent) {

        operatorNameComboBox.setValue(null);
        serviceTypeComboBox.setValue(null);

        locationTextField.clear();
        qualityStatusTextField.clear();
        serviceRemarksTextField.clear();
        outputLabel.clear();
    }

    @javafx.fxml.FXML
    public void SearchOnAction(ActionEvent actionEvent) {

        String operatorName = operatorNameComboBox.getValue();
        String serviceType = serviceTypeComboBox.getValue();
        String area = locationTextField.getText();

        qualityStatusTextField.clear();
        serviceRemarksTextField.clear();

        if (operatorName == null
                || serviceType == null
                || area.isEmpty()) {

            outputLabel.setText(
                    "Please complete all search information."
            );
            return;
        }

        for (ServiceQualityInquiry quality : qualityList) {

            if (quality.getOperatorName().equals(operatorName)
                    && quality.getServiceType().equals(serviceType)
                    && quality.getArea().equals(area)) {

                qualityStatusTextField.setText(
                        quality.getQualityStatus()
                );

                serviceRemarksTextField.setText(
                        quality.getServiceRemarks()
                );

                outputLabel.setText(
                        "Service Quality Information Found."
                );

                return;
            }
        }

        outputLabel.setText(
                "No matching service quality information found."
        );
    }

    public ArrayList<ServiceQualityInquiry> loadServiceQuality()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        ServiceQualityInquiry quality;

        ArrayList<ServiceQualityInquiry> qualityRecords =
                new ArrayList<>();

        f = new File("ServiceQuality.bin");

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                quality = (ServiceQualityInquiry) ois.readObject();

                qualityRecords.add(quality);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return qualityRecords;
    }

    @javafx.fxml.FXML
    public void BackToDashBoardOnAction(ActionEvent actionEvent) {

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