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

public class CreateInvoiceController
{
    @javafx.fxml.FXML
    private ComboBox<String> operatorComboBox;
    @javafx.fxml.FXML
    private Label operatorErrorLabel;
    @javafx.fxml.FXML
    private ComboBox<String> feeTypeComboBox;
    @javafx.fxml.FXML
    private Label feeTypeErrorLabel;
    @javafx.fxml.FXML
    private TextField billingMonthTextField;
    @javafx.fxml.FXML
    private Label billingMonthErrorLabel;
    @javafx.fxml.FXML
    private TextField amountTextField;
    @javafx.fxml.FXML
    private Label amountErrorLabel;
    @javafx.fxml.FXML
    private TextField dueDateTextField;
    @javafx.fxml.FXML
    private Label dueDateErrorLabel;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        operatorErrorLabel.setText("");
        feeTypeErrorLabel.setText("");
        billingMonthErrorLabel.setText("");
        amountErrorLabel.setText("");
        dueDateErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        operatorComboBox.getItems().addAll("Grameenphone", "Robi", "Banglalink", "Teletalk", "Other");
        feeTypeComboBox.getItems().addAll("License Fee", "Spectrum Fee", "Revenue Share", "Other");
    }

    private void clearForm(){
        operatorComboBox.setValue(null);
        feeTypeComboBox.setValue(null);
        billingMonthTextField.clear();
        amountTextField.clear();
        dueDateTextField.clear();
        clearMessages();
    }

    @javafx.fxml.FXML
    public void createInvoiceButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if(operatorComboBox.getValue() == null){
            operatorErrorLabel.setText("Please select the telecom operator");
            return;
        }
        if(feeTypeComboBox.getValue() == null){
            feeTypeErrorLabel.setText("Please select the fee type");
            return;
        }
        String billingMonth = billingMonthTextField.getText().trim();
        if( !billingMonth.matches("(0[1-9]|1[0-2])-[0-9]{4}") ){
            billingMonthErrorLabel.setText("Billing month must be in MM-YYYY format");
            return;
        }
        if( !amountTextField.getText().trim().matches("[0-9]+(\\.[0-9]+)?") || Double.parseDouble(amountTextField.getText().trim()) <= 0 ){
            amountErrorLabel.setText("Amount must be a positive number");
            return;
        }
        LocalDate dueDate = null;
        try{
            dueDate = LocalDate.parse(dueDateTextField.getText().trim(), java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT));
        }
        catch(Exception e){
            dueDate = null;
        }
        if(dueDate == null){
            dueDateErrorLabel.setText("Due date must be a valid date in DD-MM-YYYY format");
            return;
        }
        if(dueDate.isBefore(LocalDate.now())){
            dueDateErrorLabel.setText("Due date must be today or a future date");
            return;
        }
        AlertBox.showInfo("Invoice created successfully.");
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
