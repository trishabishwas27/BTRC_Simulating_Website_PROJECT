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

public class RecordExpenseController
{
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private Label categoryErrorLabel;
    @javafx.fxml.FXML
    private TextField amountTextField;
    @javafx.fxml.FXML
    private Label amountErrorLabel;
    @javafx.fxml.FXML
    private TextField expenseDateTextField;
    @javafx.fxml.FXML
    private Label expenseDateErrorLabel;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private Label descriptionErrorLabel;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        categoryErrorLabel.setText("");
        amountErrorLabel.setText("");
        expenseDateErrorLabel.setText("");
        descriptionErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        categoryComboBox.getItems().addAll("Salaries", "Equipment", "Maintenance", "Utilities", "Other");
    }

    private void clearForm(){
        categoryComboBox.setValue(null);
        amountTextField.clear();
        expenseDateTextField.clear();
        descriptionTextArea.clear();
        clearMessages();
    }

    @javafx.fxml.FXML
    public void recordExpenseButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if(categoryComboBox.getValue() == null){
            categoryErrorLabel.setText("Please select an expense category");
            return;
        }
        if( !amountTextField.getText().trim().matches("[0-9]+(\\.[0-9]+)?") || Double.parseDouble(amountTextField.getText().trim()) <= 0 ){
            amountErrorLabel.setText("Amount must be a positive number");
            return;
        }
        LocalDate expenseDate = null;
        try{
            expenseDate = LocalDate.parse(expenseDateTextField.getText().trim(), java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT));
        }
        catch(Exception e){
            expenseDate = null;
        }
        if(expenseDate == null){
            expenseDateErrorLabel.setText("Expense date must be a valid date in DD-MM-YYYY format");
            return;
        }
        if(expenseDate.isAfter(LocalDate.now())){
            expenseDateErrorLabel.setText("Expense date cannot be in the future");
            return;
        }
        String description = descriptionTextArea.getText().trim();
        if(description.isEmpty()){
            descriptionErrorLabel.setText("Description cannot be empty");
            return;
        }
        AlertBox.showInfo("Expense recorded successfully.");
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
