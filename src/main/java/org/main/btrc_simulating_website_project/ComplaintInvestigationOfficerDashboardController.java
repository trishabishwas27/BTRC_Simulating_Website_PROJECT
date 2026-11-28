package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class ComplaintInvestigationOfficerDashboardController
{
    @javafx.fxml.FXML
    private Label loggedInOfficerLabel;
    @javafx.fxml.FXML
    private TextField ticketIdTextField;
    @javafx.fxml.FXML
    private TextField operatorTextField;
    @javafx.fxml.FXML
    private TextField categoryTextField;
    @javafx.fxml.FXML
    private TableView<Object> complaintQueueTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> priorityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> statusTableColumn;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {
        ArrayList<Complaint> complaintList = new ArrayList<>();
        File f = new File("Complaint.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                Complaint c = (Complaint) ois.readObject();
                complaintList.add(c);
            }
        } catch (Exception e) {
            // ফাইল রিডিং শেষ
        }

        String id = ticketIdTextField.getText();
        String op = operatorTextField.getText();
        String cat = categoryTextField.getText();

        complaintQueueTableView.getItems().clear();
        for (Complaint c : complaintList) {
            if ((id.isEmpty() || c.getTicketId().equals(id)) &&
                    (op.isEmpty() || c.getOperator().equals(op)) &&
                    (cat.isEmpty() || c.getCategory().equals(cat))) {
                complaintQueueTableView.getItems().add(c);
            }
        }
    }

    @javafx.fxml.FXML
    public void investigateComplaintButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("InvestigateComplaint.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

    @javafx.fxml.FXML
    public void communicateWithOperatorButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CommunicateWithOperator.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

    @javafx.fxml.FXML
    public void warningIssuanceButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("WarningIssuance.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

    @javafx.fxml.FXML
    public void complaintTicketClosureButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ComplaintTicketClosure.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

    @javafx.fxml.FXML
    public void complaintAnalyticsButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ComplaintAnalytics.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

    @javafx.fxml.FXML
    public void repeatOffenderMonitoringButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("RepeatOffenderFlagging.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

    @javafx.fxml.FXML
    public void disputeMediationButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("OperatorMediation.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

    @javafx.fxml.FXML
    public void closedCasesAppealsButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ReopenClosedCase.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

}