package Farah_Bushra_2520877.TelecomOperatorRepresentive;

import Farah_Bushra_2520877.Helper;
import Farah_Bushra_2520877.CitizenServiceUser.AppendableObjectOutputStream;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class RegulatoryFeePaymentRecordViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> feeTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker paymentDateDatePicker;
    @javafx.fxml.FXML
    private TextField amountPaidTextField;
    @javafx.fxml.FXML
    private TextField operatorNameTextField;
    @javafx.fxml.FXML
    private TextField transactionReferenceTextField;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodComboBox;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private TableColumn<RegulatoryFeePaymentRecord, Integer> amountTableCol;
    @javafx.fxml.FXML
    private TableColumn<RegulatoryFeePaymentRecord, String> refferenceTableCol;
    @javafx.fxml.FXML
    private TableColumn<RegulatoryFeePaymentRecord, String> operatorTableCol;
    @javafx.fxml.FXML
    private TableColumn<RegulatoryFeePaymentRecord, String> methodTableCol;
    @javafx.fxml.FXML
    private TableView<RegulatoryFeePaymentRecord> tableView;
    @javafx.fxml.FXML
    private TableColumn<RegulatoryFeePaymentRecord, LocalDate> dateTableCOl;
    @javafx.fxml.FXML
    private TableColumn<RegulatoryFeePaymentRecord, String> feeTypeTableCol;
    @javafx.fxml.FXML
    private TableColumn<RegulatoryFeePaymentRecord, String> remarksTableCol;
    @javafx.fxml.FXML
    private TextField outputLabel;

    private ArrayList<RegulatoryFeePaymentRecord> paymentList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        feeTypeComboBox.getItems().addAll(
                "License Fee",
                "Spectrum Fee",
                "Renewal Fee",
                "Annual Regulatory Fee",
                "Other"
        );

        paymentMethodComboBox.getItems().addAll(
                "Bank Transfer",
                "Bank Deposit",
                "Cheque",
                "Online Payment"
        );

        operatorTableCol.setCellValueFactory(
                new PropertyValueFactory<>("operatorName")
        );

        feeTypeTableCol.setCellValueFactory(
                new PropertyValueFactory<>("feeType")
        );

        amountTableCol.setCellValueFactory(
                new PropertyValueFactory<>("amountPaid")
        );

        methodTableCol.setCellValueFactory(
                new PropertyValueFactory<>("paymentMethod")
        );

        refferenceTableCol.setCellValueFactory(
                new PropertyValueFactory<>("transactionReference")
        );

        dateTableCOl.setCellValueFactory(
                new PropertyValueFactory<>("paymentDate")
        );

        remarksTableCol.setCellValueFactory(
                new PropertyValueFactory<>("remarks")
        );

        try {

            paymentList = loadPaymentRecords();

            showPaymentRecords();
        }
        catch (IOException e) {

            outputLabel.setText(
                    "Unable to load previous payment records."
            );
        }
    }

    @javafx.fxml.FXML
    public void ClearOnAction(ActionEvent actionEvent) {

        operatorNameTextField.clear();
        feeTypeComboBox.setValue(null);
        amountPaidTextField.clear();
        paymentMethodComboBox.setValue(null);
        transactionReferenceTextField.clear();
        paymentDateDatePicker.setValue(null);
        remarksTextArea.clear();
        outputLabel.clear();
    }

    @javafx.fxml.FXML
    public void SubmitPaymentRecordOnAction(ActionEvent actionEvent) {

        String operatorName = operatorNameTextField.getText();
        String feeType = feeTypeComboBox.getValue();
        String amount = amountPaidTextField.getText();
        String paymentMethod = paymentMethodComboBox.getValue();

        String transactionReference =
                transactionReferenceTextField.getText();

        LocalDate paymentDate = paymentDateDatePicker.getValue();

        String remarks = remarksTextArea.getText();

        if (operatorName.isEmpty()
                || feeType == null
                || amount.isEmpty()
                || paymentMethod == null
                || transactionReference.isEmpty()
                || paymentDate == null
                || remarks.isEmpty()) {

            outputLabel.setText(
                    "Please complete all required information."
            );
            return;
        }

        int amountPaid;

        try {

            amountPaid = Integer.parseInt(amount);
        }
        catch (Exception e) {

            outputLabel.setText(
                    "Please enter a valid payment amount."
            );
            return;
        }

        if (amountPaid <= 0) {

            outputLabel.setText(
                    "Payment amount must be positive."
            );
            return;
        }

        if (paymentDate.isAfter(LocalDate.now())) {

            outputLabel.setText(
                    "Payment date cannot be in the future."
            );
            return;
        }

        try {

            paymentList = loadPaymentRecords();
        }
        catch (IOException e) {

            outputLabel.setText(
                    "Unable to load previous payment records."
            );
            return;
        }

        for (RegulatoryFeePaymentRecord payment : paymentList) {

            if (payment.getTransactionReference()
                    .equals(transactionReference)) {

                outputLabel.setText(
                        "Transaction reference already exists."
                );
                return;
            }
        }

        RegulatoryFeePaymentRecord payment =
                new RegulatoryFeePaymentRecord(
                        operatorName,
                        feeType,
                        amountPaid,
                        paymentMethod,
                        transactionReference,
                        paymentDate,
                        remarks
                );

        try {

            File f;
            FileOutputStream fos;
            ObjectOutputStream oos;

            f = new File("RegulatoryFeePaymentRecord.bin");

            if (f.exists()) {

                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {

                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(payment);
            oos.close();

            paymentList.add(payment);

            showPaymentRecords();

            outputLabel.setText(
                    "Payment Record Submitted Successfully."
            );
        }
        catch (Exception e) {

            outputLabel.setText(
                    "Payment Record Submission Failed."
            );
        }
    }

    public ArrayList<RegulatoryFeePaymentRecord> loadPaymentRecords()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        RegulatoryFeePaymentRecord payment;

        ArrayList<RegulatoryFeePaymentRecord> records =
                new ArrayList<>();

        f = new File("RegulatoryFeePaymentRecord.bin");

        if (!f.exists()) {

            return records;
        }

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                payment =
                        (RegulatoryFeePaymentRecord) ois.readObject();

                records.add(payment);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return records;
    }

    public void showPaymentRecords() {

        tableView.getItems().clear();

        for (RegulatoryFeePaymentRecord payment : paymentList) {

            tableView.getItems().add(payment);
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