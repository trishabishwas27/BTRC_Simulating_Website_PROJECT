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
import java.util.ArrayList;

public class SubmitNetworkExpansionNotificationViewController
{
    @javafx.fxml.FXML
    private TextArea expansionDescriptionTextArea;
    @javafx.fxml.FXML
    private TextField outputLabel;
    @javafx.fxml.FXML
    private TextField numberOfNewTowersTextField;
    @javafx.fxml.FXML
    private TextField expansionAreaTextField;
    @javafx.fxml.FXML
    private DatePicker expectedStartingDateDatePicker;
    @javafx.fxml.FXML
    private TextField notificationIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> expansionTypeComboBox;
    @javafx.fxml.FXML
    private TextField notificationStatusTextField;

    private ArrayList<SubmitNetworkExpansionNotification> notificationList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        expansionTypeComboBox.getItems().addAll(
                "Coverage Expansion",
                "Capacity Expansion",
                "Technology Upgrade",
                "New Tower Installation"
        );

        notificationIdTextField.setText("Not Generated");
        notificationStatusTextField.setText("Not Submitted");

        try {

            notificationList = loadNotifications();
        }
        catch (IOException e) {

            outputLabel.setText(
                    "Unable to load previous notifications."
            );
        }
    }

    @javafx.fxml.FXML
    public void SubmitNotificationOnAction(ActionEvent actionEvent) {

        String area = expansionAreaTextField.getText();
        String type = expansionTypeComboBox.getValue();
        String towers = numberOfNewTowersTextField.getText();

        LocalDate date =
                expectedStartingDateDatePicker.getValue();

        String description =
                expansionDescriptionTextArea.getText();

        if (area.isEmpty()
                || type == null
                || towers.isEmpty()
                || date == null
                || description.isEmpty()) {

            outputLabel.setText(
                    "Please complete all required information."
            );
            return;
        }

        int numberOfTowers;

        try {

            numberOfTowers = Integer.parseInt(towers);
        }
        catch (Exception e) {

            outputLabel.setText(
                    "Please enter a valid whole number of towers."
            );
            return;
        }

        if (numberOfTowers < 0) {

            outputLabel.setText(
                    "Number of towers cannot be negative."
            );
            return;
        }

        if (date.isBefore(LocalDate.now())) {

            outputLabel.setText(
                    "Expected starting date cannot be in the past."
            );
            return;
        }

        try {

            notificationList = loadNotifications();
        }
        catch (IOException e) {

            outputLabel.setText(
                    "Unable to load previous notifications."
            );
            return;
        }

        String notificationId =
                "" + (notificationList.size() + 1);

        String notificationStatus = "Submitted";

        SubmitNetworkExpansionNotification n =
                new SubmitNetworkExpansionNotification(
                        area,
                        type,
                        numberOfTowers,
                        date,
                        description,
                        notificationId,
                        notificationStatus
                );

        try {

            File f;
            FileOutputStream fos;
            ObjectOutputStream oos;

            f = new File("NetworkExpansionNotification.bin");

            if (f.exists()) {

                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {

                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(n);
            oos.close();

            notificationList.add(n);

            notificationIdTextField.setText(notificationId);

            notificationStatusTextField.setText(
                    notificationStatus
            );

            outputLabel.setText(
                    "Network Expansion Notification Submitted Successfully."
            );
        }
        catch (Exception e) {

            outputLabel.setText(
                    "Notification submission failed."
            );
        }
    }

    public ArrayList<SubmitNetworkExpansionNotification> loadNotifications()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        SubmitNetworkExpansionNotification n;

        ArrayList<SubmitNetworkExpansionNotification> records =
                new ArrayList<>();

        f = new File("NetworkExpansionNotification.bin");

        if (!f.exists()) {

            return records;
        }

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                n = (SubmitNetworkExpansionNotification)
                        ois.readObject();

                records.add(n);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return records;
    }

    @javafx.fxml.FXML
    public void BackToDashBoardOnAction(ActionEvent actionEvent) {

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