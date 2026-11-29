package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ComplaintInvestigationOfficerDashboardController {

    @FXML
    private Label loggedInOfficerLabel;
    @FXML
    private TextField ticketIdTextField;
    @FXML
    private TextField operatorTextField;
    @FXML
    private TextField categoryTextField;
    @FXML
    private TableView<Object> complaintQueueTableView;
    @FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> categoryTableColumn;
    @FXML
    private TableColumn<Object, String> priorityTableColumn;
    @FXML
    private TableColumn<Object, String> statusTableColumn;

    @FXML
    public void initialize() {
        complaintQueueTableView.getItems().setAll(BinFileHandler.loadAll("Complaint.bin"));
    }

    @FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void investigateComplaintButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "InvestigateComplaint.fxml");
    }

    @FXML
    public void communicateWithOperatorButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "CommunicateWithOperator.fxml");
    }

    @FXML
    public void warningIssuanceButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "WarningIssuance.fxml");
    }

    @FXML
    public void complaintTicketClosureButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintTicketClosure.fxml");
    }

    @FXML
    public void complaintAnalyticsButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintAnalytics.fxml");
    }

    @FXML
    public void repeatOffenderMonitoringButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "RepeatOffenderFlagging.fxml");
    }

    @FXML
    public void disputeMediationButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "OperatorMediation.fxml");
    }

    @FXML
    public void closedCasesAppealsButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ReopenClosedCase.fxml");
    }
}
