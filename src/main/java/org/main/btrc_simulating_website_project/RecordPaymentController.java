package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;

public class RecordPaymentController
{
    @javafx.fxml.FXML
    private TextField invoiceIdTextField;
    @javafx.fxml.FXML
    private Label invoiceIdErrorLabel;
    @javafx.fxml.FXML
    private Label invoiceSummaryLabel;
    @javafx.fxml.FXML
    private TextField paymentAmountTextField;
    @javafx.fxml.FXML
    private Label paymentAmountErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodComboBox;
    @javafx.fxml.FXML
    private Label paymentMethodErrorLabel;
    @javafx.fxml.FXML
    private TextField referenceNoTextField;
    @javafx.fxml.FXML
    private Label referenceNoErrorLabel;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        invoiceIdErrorLabel.setText("");
        paymentAmountErrorLabel.setText("");
        paymentMethodErrorLabel.setText("");
        referenceNoErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        paymentMethodComboBox.getItems().addAll("Bank Transfer", "Cheque", "Online Payment");
    }

    private Object selectedInvoice = null;

    private void clearForm(){
        selectedInvoice = null;
        invoiceIdTextField.clear();
        invoiceSummaryLabel.setText("Invoice Summary:");
        paymentAmountTextField.clear();
        paymentMethodComboBox.setValue(null);
        referenceNoTextField.clear();
        clearMessages();
    }

    @javafx.fxml.FXML
    public void findInvoiceButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        selectedInvoice = null;
        invoiceSummaryLabel.setText("Invoice Summary:");
        String invoiceId = invoiceIdTextField.getText().trim();
        if(invoiceId.isEmpty()){
            invoiceIdErrorLabel.setText("Invoice ID cannot be empty");
            return;
        }
        AlertBox.showError("Invoice not found or already settled");
    }

    @javafx.fxml.FXML
    public void recordPaymentButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if( !paymentAmountTextField.getText().trim().matches("[0-9]+(\\.[0-9]+)?") || Double.parseDouble(paymentAmountTextField.getText().trim()) <= 0 ){
            paymentAmountErrorLabel.setText("Payment amount must be a positive number");
            return;
        }
        if(paymentMethodComboBox.getValue() == null){
            paymentMethodErrorLabel.setText("Please select the payment method");
            return;
        }
        String referenceNo = referenceNoTextField.getText().trim();
        if(referenceNo.isEmpty()){
            referenceNoErrorLabel.setText("Reference number cannot be blank");
            return;
        }
        AlertBox.showInfo("Payment recorded successfully.");
        clearForm();
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setContentText("Discard the form and return to the dashboard?");
        if( confirmAlert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK ){
            clearForm();
            backToDashboardButtonOnAction(actionEvent);
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FinanceOfficerDashboard.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage)((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.setTitle("Finance Officer Dashboard");
            currentStage.show();

            FinanceOfficerDashboardController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
