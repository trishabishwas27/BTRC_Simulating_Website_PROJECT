package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ComplaintAnalyticsController {

    @FXML
    private Label totalComplaintsLabel;
    @FXML
    private Label avgResolutionTimeLabel;
    @FXML
    private Label operatorFaultRateLabel;
    @FXML
    private DatePicker startDateDatePicker;
    @FXML
    private DatePicker endDateDatePicker;
    @FXML
    private ComboBox<String> telecomOperatorComboBox;
    @FXML
    private ComboBox<String> complaintCategoryComboBox;
    @FXML
    private ComboBox<String> ticketStatusComboBox;
    @FXML
    private TableView<Object> summaryMetricsTableView;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> categoryTableColumn;
    @FXML
    private TableColumn<Object, String> totalComplaintsTableColumn;
    @FXML
    private TableColumn<Object, String> slaComplianceTableColumn;
    @FXML
    private TableColumn<Object, String> faultPercentageTableColumn;
    @FXML
    private ComboBox<String> exportFormatComboBox;

    @FXML
    public void initialize() {
        exportFormatComboBox.getItems().addAll("PDF", "CSV");
    }

    @FXML
    public void generateAnalyticsButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void exportReportButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ComplaintInvestigationOfficerDashboard.fxml");
    }
}
