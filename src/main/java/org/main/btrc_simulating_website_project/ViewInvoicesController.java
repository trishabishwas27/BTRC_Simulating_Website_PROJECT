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

public class ViewInvoicesController
{
    @javafx.fxml.FXML
    private ComboBox<String> statusFilterComboBox;
    @javafx.fxml.FXML
    private Label messageLabel;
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
    private TableColumn<Object, Object> statusTableColumn;

    private int officerId;

    public void receiveOfficerId(int id){
        officerId = id;
    }

    // clears every red message on this screen
    private void clearMessages(){
        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void initialize() {
        statusFilterComboBox.getItems().addAll("All", "Unpaid", "Partially Paid", "Paid", "Overdue");
        invoiceIdTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("invoiceId"));
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operatorName"));
        feeTypeTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("feeType"));
        billingMonthTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("billingMonth"));
        amountTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("amount"));
        dueDateTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("dueDate"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("displayStatus"));
        loadAllInvoicesToTable();
    }

    private ArrayList<Object> invoiceList = new ArrayList<Object>();

    private void loadAllInvoicesToTable(){
        invoicesTableView.getItems().clear();
        messageLabel.setText("No invoices found.");
    }

    @javafx.fxml.FXML
    public void statusFilterComboBoxOnAction(ActionEvent actionEvent) {
        clearMessages();
        invoicesTableView.getItems().clear();
        messageLabel.setText("No invoices found for the selected status.");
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
