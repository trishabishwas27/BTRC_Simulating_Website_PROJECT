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

public class OperatorStatementController
{
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private Label searchErrorLabel;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TableView<Object> statementTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> invoiceIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> feeTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> billingMonthTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> amountTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> amountPaidTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> balanceTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> statusTableColumn;
    @javafx.fxml.FXML
    private Label totalInvoicedLabel;
    @javafx.fxml.FXML
    private Label totalPaidLabel;
    @javafx.fxml.FXML
    private Label totalBalanceLabel;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        searchErrorLabel.setText("");
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        invoiceIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("invoiceId"));
        feeTypeTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("feeType"));
        billingMonthTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("billingMonth"));
        amountTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("amount"));
        amountPaidTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("amountPaid"));
        balanceTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("balance"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("displayStatus"));
    }

    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        statementTableView.getItems().clear();
        totalInvoicedLabel.setText("Total Invoiced:");
        totalPaidLabel.setText("Total Paid:");
        totalBalanceLabel.setText("Total Balance:");
        String searchText = searchTextField.getText().trim();
        if(searchText.isEmpty()){
            searchErrorLabel.setText("Please enter an operator name or Operator ID");
            return;
        }
        messageLabel.setText("No account records found for the entered operator.");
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
