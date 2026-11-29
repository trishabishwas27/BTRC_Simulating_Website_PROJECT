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

public class FinanceOfficerDashboardController
{
    @javafx.fxml.FXML
    private Label welcomeLabel;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
        welcomeLabel.setText("Welcome! Your ID: " + officerId);
    }

    @javafx.fxml.FXML
    public void initialize() {
    }

    // loads the next FXML on the SAME stage (window) and returns the loader so the caller can reach the next controller
    private FXMLLoader switchTo(ActionEvent actionEvent, String fxmlFile, String windowTitle) throws Exception {
        FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
        Scene nextScene = new Scene(myFxmlLoader.load());
        Stage currentStage = (Stage)((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.setTitle(windowTitle);
        currentStage.show();
        return myFxmlLoader;
    }

    @javafx.fxml.FXML
    public void createInvoiceButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "CreateInvoice.fxml", "Create Invoice");
            CreateInvoiceController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void viewInvoicesButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "ViewInvoices.fxml", "View Invoices");
            ViewInvoicesController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void recordPaymentButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "RecordPayment.fxml", "Record Payment");
            RecordPaymentController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void outstandingDuesButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "OutstandingDues.fxml", "Outstanding Dues");
            OutstandingDuesController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void operatorStatementButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "OperatorStatement.fxml", "Operator Statement");
            OperatorStatementController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void updateInvoiceButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "UpdateInvoice.fxml", "Update Invoice");
            UpdateInvoiceController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void recordExpenseButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "RecordExpense.fxml", "Record Expense");
            RecordExpenseController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void financialReportButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = switchTo(actionEvent, "FinancialReport.fxml", "Financial Report");
            FinancialReportController nextController = myFxmlLoader.getController();
            nextController.receiveOfficerId(officerId);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
