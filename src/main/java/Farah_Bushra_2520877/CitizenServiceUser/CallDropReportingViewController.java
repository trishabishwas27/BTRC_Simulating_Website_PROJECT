package Farah_Bushra_2520877.CitizenServiceUser;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class CallDropReportingViewController
{
    @javafx.fxml.FXML
    private DatePicker callDropDateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> operatorNameComboBox;
    @javafx.fxml.FXML
    private TextField mobileNumberTextField;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private TextField locationTextField;
    @javafx.fxml.FXML
    private TextField callDropTimeTextField;
    @javafx.fxml.FXML
    private TableColumn<CallDropReporting, String> mobileNoTableCol;
    @javafx.fxml.FXML
    private TableColumn<CallDropReporting, String> operatorNameTableCol;
    @javafx.fxml.FXML
    private TableColumn<CallDropReporting, LocalDate> callDropDateTableCol;
    @javafx.fxml.FXML
    private TableView<CallDropReporting> TableViewCallDropReport;
    @javafx.fxml.FXML
    private TableColumn<CallDropReporting, String> callDropTimeTableCol;
    @javafx.fxml.FXML
    private TextField outputLabel;
    @javafx.fxml.FXML
    private TableColumn<CallDropReporting, String> remarksTableCol;
    @javafx.fxml.FXML
    private TableColumn<CallDropReporting, String> locationTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterOperatorComboBox;

    private ArrayList<CallDropReporting> callDropList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        operatorNameComboBox.getItems().addAll(
                "Banglalink", "Grameenphone",
                "Robi", "Airtel", "Teletalk"
        );

        filterOperatorComboBox.getItems().addAll(
                "Banglalink", "Grameenphone",
                "Robi", "Airtel", "Teletalk"
        );

        operatorNameTableCol.setCellValueFactory(
                new PropertyValueFactory<>("operatorName")
        );

        mobileNoTableCol.setCellValueFactory(
                new PropertyValueFactory<>("mobileNumber")
        );

        callDropDateTableCol.setCellValueFactory(
                new PropertyValueFactory<>("callDropDate")
        );

        callDropTimeTableCol.setCellValueFactory(
                new PropertyValueFactory<>("callDropTime")
        );

        locationTableCol.setCellValueFactory(
                new PropertyValueFactory<>("location")
        );

        remarksTableCol.setCellValueFactory(
                new PropertyValueFactory<>("remarks")
        );

        try {

            callDropList = loadCallDropReports();

            for (CallDropReporting report : callDropList) {

                TableViewCallDropReport.getItems().add(report);
            }
        }
        catch (IOException e) {

            outputLabel.setText("Unable to load reports.");
        }
    }

    @javafx.fxml.FXML
    public void ClearOnAction(ActionEvent actionEvent) {

        operatorNameComboBox.setValue(null);
        mobileNumberTextField.clear();
        callDropTimeTextField.clear();
        callDropDateDatePicker.setValue(null);
        locationTextField.clear();
        remarksTextArea.clear();
        outputLabel.clear();
    }

    @javafx.fxml.FXML
    public void SubmitOnAction(ActionEvent actionEvent) {

        String operatorName = operatorNameComboBox.getValue();
        String mobileNumber = mobileNumberTextField.getText();
        String callDropTime = callDropTimeTextField.getText();
        String location = locationTextField.getText();
        String remarks = remarksTextArea.getText();
        LocalDate callDropDate = callDropDateDatePicker.getValue();

        if (operatorName == null
                || mobileNumber.isEmpty()
                || callDropTime.isEmpty()
                || callDropDate == null
                || location.isEmpty()
                || remarks.isEmpty()) {

            outputLabel.setText("Please complete all information.");
            return;
        }

        CallDropReporting report = new CallDropReporting(
                operatorName,
                mobileNumber,
                callDropTime,
                location,
                remarks,
                callDropDate
        );

        try {

            File f;
            FileOutputStream fos;
            ObjectOutputStream oos;

            f = new File("CallDropReport.bin");

            if (f.exists()) {

                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {

                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(report);
            oos.close();

            callDropList.add(report);

            TableViewCallDropReport.getItems().clear();

            for (CallDropReporting r : callDropList) {

                TableViewCallDropReport.getItems().add(r);
            }

            filterOperatorComboBox.setValue(null);

            outputLabel.setText(
                    "Call Drop Report Submitted Successfully."
            );
        }
        catch (Exception e) {

            outputLabel.setText(
                    "Call Drop Report Submission Failed."
            );
        }
    }

    @javafx.fxml.FXML
    public void ShowAllOnAction(ActionEvent actionEvent) {

        TableViewCallDropReport.getItems().clear();

        for (CallDropReporting report : callDropList) {

            TableViewCallDropReport.getItems().add(report);
        }

        filterOperatorComboBox.setValue(null);

        outputLabel.setText("All Call Drop Reports Displayed.");
    }

    @javafx.fxml.FXML
    public void FilterOnAction(ActionEvent actionEvent) {

        String operatorName = filterOperatorComboBox.getValue();

        if (operatorName == null) {

            outputLabel.setText("Please select an operator.");
            return;
        }

        TableViewCallDropReport.getItems().clear();

        for (CallDropReporting report : callDropList) {

            if (report.getOperatorName().equals(operatorName)) {

                TableViewCallDropReport.getItems().add(report);
            }
        }

        if (TableViewCallDropReport.getItems().isEmpty()) {

            outputLabel.setText("No matching reports found.");
        }
        else {

            outputLabel.setText("Filtered Reports Displayed.");
        }
    }

    public ArrayList<CallDropReporting> loadCallDropReports()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        CallDropReporting report;

        ArrayList<CallDropReporting> reportList =
                new ArrayList<>();

        f = new File("CallDropReport.bin");

        if (!f.exists()) {

            return reportList;
        }

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                report = (CallDropReporting) ois.readObject();

                reportList.add(report);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return reportList;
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