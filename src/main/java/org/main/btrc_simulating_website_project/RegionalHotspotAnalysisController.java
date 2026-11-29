package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class RegionalHotspotAnalysisController {

    @FXML
    private DatePicker startDateDatePicker;
    @FXML
    private DatePicker endDateDatePicker;
    @FXML
    private ComboBox<String> divisionComboBox;
    @FXML
    private ComboBox<String> districtComboBox;
    @FXML
    private ComboBox<String> telecomOperatorComboBox;
    @FXML
    private ComboBox<String> technologyComboBox;
    @FXML
    private TableView<Object> regionalHotspotTableTableView;
    @FXML
    private TableColumn<Object, String> areaTableColumn;
    @FXML
    private TableColumn<Object, String> outageCountTableColumn;
    @FXML
    private TableColumn<Object, String> downtimeHoursTableColumn;
    @FXML
    private TableColumn<Object, String> affectedUsersTableColumn;
    @FXML
    private TableColumn<Object, String> hotspotStatusTableColumn;
    @FXML
    private Label fiberCutPercentageLabel;
    @FXML
    private Label powerFailurePercentageLabel;
    @FXML
    private Label equipmentPercentageLabel;

    @FXML
    public void initialize() {
        technologyComboBox.getItems().addAll("2G", "3G", "4G", "5G", "Broadband");
    }

    @FXML
    public void analyzeHotspotsButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void exportHotspotReportCsvButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }
}
