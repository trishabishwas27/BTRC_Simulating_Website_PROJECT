
package Farah_Bushra_2520877.CitizenServiceUser;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.ArrayList;

public class DeviceIMEIVerficationViewController
{
    @javafx.fxml.FXML
    private TextField deviceStatusTextField;
    @javafx.fxml.FXML
    private TextField IMEINumberTextField;
    @javafx.fxml.FXML
    private TextField deviceModelTextField;
    @javafx.fxml.FXML
    private TextField verificationStatusTextField;
    @javafx.fxml.FXML
    private TextField deviceBrandTextField;
    @javafx.fxml.FXML
    private TextField outputLabel;

    private ArrayList<DeviceIMEIVerification> deviceList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        File f = new File("DeviceRegistry.bin");

        if (f.exists()) {

            try {

                deviceList = loadDeviceRecords();
            }
            catch (IOException e) {

                outputLabel.setText("Unable to load device records.");
            }
        }
        else {

            deviceList.add(new DeviceIMEIVerification(
                    "111111111111119",
                    "Samsung", "Galaxy A15",
                    "Registered", "Verified"
            ));

            deviceList.add(new DeviceIMEIVerification(
                    "222222222222228",
                    "Xiaomi", "Redmi Note 13",
                    "Unregistered", "Not Verified"
            ));

            deviceList.add(new DeviceIMEIVerification(
                    "333333333333337",
                    "Apple", "iPhone 13",
                    "Blocked", "Verified"
            ));
        }
    }

    @javafx.fxml.FXML
    public void ClearOnAction(ActionEvent actionEvent) {

        IMEINumberTextField.clear();
        deviceBrandTextField.clear();
        deviceModelTextField.clear();
        deviceStatusTextField.clear();
        verificationStatusTextField.clear();
        outputLabel.clear();
    }

    @javafx.fxml.FXML
    public void VerifyOnAction(ActionEvent actionEvent) {

        String imeiNumber = IMEINumberTextField.getText();

        deviceBrandTextField.clear();
        deviceModelTextField.clear();
        deviceStatusTextField.clear();
        verificationStatusTextField.clear();

        if (imeiNumber.isEmpty()) {

            outputLabel.setText("Please enter IMEI number.");
            return;
        }

        if (imeiNumber.length() != 15) {

            outputLabel.setText("IMEI number must contain 15 digits.");
            return;
        }

        for (DeviceIMEIVerification device : deviceList) {

            if (device.getIMEINumber().equals(imeiNumber)) {

                deviceBrandTextField.setText(
                        device.getDeviceBrand()
                );

                deviceModelTextField.setText(
                        device.getDeviceModel()
                );

                deviceStatusTextField.setText(
                        device.getDeviceStatus()
                );

                verificationStatusTextField.setText(
                        device.getVerificationStatus()
                );

                outputLabel.setText("Device Information Found.");

                return;
            }
        }

        outputLabel.setText("No matching device information found.");
    }

    public ArrayList<DeviceIMEIVerification> loadDeviceRecords()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        DeviceIMEIVerification device;

        ArrayList<DeviceIMEIVerification> deviceRecords =
                new ArrayList<>();

        f = new File("DeviceRegistry.bin");

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                device = (DeviceIMEIVerification) ois.readObject();

                deviceRecords.add(device);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return deviceRecords;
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