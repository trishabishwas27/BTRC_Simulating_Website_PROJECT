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

public class OutstandingDuesController
{
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TableView<Object> duesTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> unpaidCountTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> totalOutstandingTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> earliestDueDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, Object> hasOverdueTableColumn;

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
        operatorTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("operator"));
        unpaidCountTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("unpaidCount"));
        totalOutstandingTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("totalOutstanding"));
        earliestDueDateTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("earliestDueDate"));
        hasOverdueTableColumn.setCellValueFactory(new PropertyValueFactory<Object, Object>("hasOverdue"));
    }

    @javafx.fxml.FXML
    public void loadDuesButtonOnAction(ActionEvent actionEvent) {
        clearMessages();
        duesTableView.getItems().clear();
        messageLabel.setText("No outstanding dues found.");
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
