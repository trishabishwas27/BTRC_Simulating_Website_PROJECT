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

public class FinancialReportController
{
    @javafx.fxml.FXML
    private TextField reportMonthTextField;
    @javafx.fxml.FXML
    private Label reportMonthErrorLabel;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TableView<Object> reportTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> totalInvoicedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> totalCollectedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> totalOutstandingTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> totalExpensesTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> netBalanceTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> topOperatorTableColumn;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        reportMonthErrorLabel.setText("");
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        totalInvoicedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("totalInvoiced"));
        totalCollectedTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("totalCollected"));
        totalOutstandingTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("totalOutstanding"));
        totalExpensesTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("totalExpenses"));
        netBalanceTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("netBalance"));
        topOperatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("topOperator"));
    }

    @javafx.fxml.FXML
    public void generateReportButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        reportTableView.getItems().clear();
        String month = reportMonthTextField.getText().trim();
        if( !month.matches("(0[1-9]|1[0-2])-[0-9]{4}") ){
            reportMonthErrorLabel.setText("Report month must be in MM-YYYY format");
            return;
        }
        int reportMonth = Integer.parseInt(month.substring(0, 2));
        int reportYear = Integer.parseInt(month.substring(3));
        LocalDate today = LocalDate.now();
        if( reportYear > today.getYear() || ( reportYear == today.getYear() && reportMonth > today.getMonthValue() ) ){
            reportMonthErrorLabel.setText("Report month cannot be in the future");
            return;
        }
        messageLabel.setText("No financial records found for the selected month");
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
