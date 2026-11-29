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

public class UpdateInvoiceController
{
    @javafx.fxml.FXML
    private TableView<Object> invoicesTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> invoiceIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> feeTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> billingMonthTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> amountTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> dueDateTableColumn;
    @javafx.fxml.FXML
    private Button editInvoiceButton;
    @javafx.fxml.FXML
    private Button cancelInvoiceButton;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TextField amountTextField;
    @javafx.fxml.FXML
    private Label amountErrorLabel;
    @javafx.fxml.FXML
    private TextField dueDateTextField;
    @javafx.fxml.FXML
    private Label dueDateErrorLabel;
    @javafx.fxml.FXML
    private Button saveChangesButton;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        messageLabel.setText("");
        amountErrorLabel.setText("");
        dueDateErrorLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        invoiceIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("invoiceId"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operatorName"));
        feeTypeTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("feeType"));
        billingMonthTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("billingMonth"));
        amountTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("amount"));
        dueDateTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("dueDate"));
        loadUnpaidInvoices();
        resetEditArea();
    }

    private Object selectedInvoice = null;

    private void loadUnpaidInvoices(){
        invoicesTableView.getItems().clear();
        messageLabel.setText("No unpaid invoices found.");
    }

    private void resetEditArea(){
        selectedInvoice = null;
        amountTextField.clear();
        dueDateTextField.clear();
        amountTextField.setDisable(true);
        dueDateTextField.setDisable(true);
        editInvoiceButton.setDisable(true);
        cancelInvoiceButton.setDisable(true);
        saveChangesButton.setDisable(true);
    }


    @javafx.fxml.FXML
    public void selectInvoiceButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        resetEditArea();
        if(invoicesTableView.getSelectionModel().getSelectedItem() == null){
            messageLabel.setText("Please select an invoice row first");
            return;
        }
    }

    @javafx.fxml.FXML
    public void editInvoiceButtonOnAction(ActionEvent actionEvent) {
        // no data in this build
    }

    @javafx.fxml.FXML
    public void saveChangesButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        if( !amountTextField.getText().trim().matches("[0-9]+(\\.[0-9]+)?") || Double.parseDouble(amountTextField.getText().trim()) <= 0 ){
            amountErrorLabel.setText("Amount must be a positive number");
            return;
        }
        LocalDate newDueDate = null;
        try{
            newDueDate = LocalDate.parse(dueDateTextField.getText().trim(), java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT));
        }
        catch(Exception e){
            newDueDate = null;
        }
        if(newDueDate == null){
            dueDateErrorLabel.setText("Due date must be a valid date in DD-MM-YYYY format");
            return;
        }
        if(newDueDate.isBefore(LocalDate.now())){
            dueDateErrorLabel.setText("Due date must be today or a future date");
            return;
        }
        AlertBox.showInfo("Invoice updated successfully.");
        resetEditArea();
    }

    @javafx.fxml.FXML
    public void cancelInvoiceButtonOnAction(ActionEvent actionEvent) {
        // no data in this build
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
