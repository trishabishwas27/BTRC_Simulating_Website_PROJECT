package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class OutageHandlingController {

    @FXML
    private TableView<Object> outageTableTableView;
    @FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> areaTableColumn;
    @FXML
    private TableColumn<Object, String> technologyTableColumn;
    @FXML
    private TableColumn<Object, String> startTimeTableColumn;
    @FXML
    private TableColumn<Object, String> statusTableColumn;
    @FXML
    private TableColumn<Object, String> durationTableColumn;
    @FXML
    private TableColumn<Object, String> usersAffectedTableColumn;
    @FXML
    private TableColumn<Object, String> severityTableColumn;
    @FXML
    private ComboBox<String> sourceComboBox;
    @FXML
    private ComboBox<String> operatorComboBox;
    @FXML
    private ComboBox<String> divisionComboBox;
    @FXML
    private ComboBox<String> districtComboBox;
    @FXML
    private ComboBox<String> upazilaComboBox;
    @FXML
    private ComboBox<String> causeCategoryComboBox;
    @FXML
    private CheckBox twoGCheckBox;
    @FXML
    private CheckBox threeGCheckBox;
    @FXML
    private CheckBox fourGCheckBox;
    @FXML
    private CheckBox fiveGCheckBox;
    @FXML
    private CheckBox broadbandCheckBox;
    @FXML
    private DatePicker startDateDatePicker;
    @FXML
    private TextField startTimeTextField;
    @FXML
    private TextField estimatedUsersAffectedTextField;
    @FXML
    private ComboBox<String> severityComboBox;
    @FXML
    private TextArea descriptionTextArea;
    @FXML
    private Label currentStatusLabel;
    @FXML
    private ComboBox<String> newStatusComboBox;
    @FXML
    private DatePicker restorationDateDatePicker;
    @FXML
    private TextField restorationTimeTextField;
    @FXML
    private TextField rootCauseTextField;
    @FXML
    private TextField finalUsersAffectedTextField;

    @FXML
    public void initialize() {
        sourceComboBox.getItems().addAll("Operator Notification", "Monitoring Data", "Citizen Reports", "Media/Other");
        causeCategoryComboBox.getItems().addAll("Power Failure", "Fiber Cut", "Equipment Failure", "Planned Maintenance", "Natural Disaster", "Unknown");
        severityComboBox.getItems().addAll("Low", "Medium", "High", "Critical");
        newStatusComboBox.getItems().addAll("Ongoing", "Restored", "Closed");
        outageTableTableView.getItems().setAll(BinFileHandler.loadAll("Outage.bin"));
    }

    @FXML
    public void logOutageButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void loadRelatedCitizenComplaintsButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void saveOutageButtonOnAction(ActionEvent actionEvent) {
        int newOutageId = BinFileHandler.loadAll("Outage.bin").size() + 101;
        String area = (districtComboBox.getValue() != null) ? districtComboBox.getValue() : divisionComboBox.getValue();
        ServiceDisruption outage = new ServiceDisruption(
                newOutageId,
                area,
                operatorComboBox.getValue(),
                severityComboBox.getValue(),
                "Ongoing"
        );
        BinFileHandler.save("Outage.bin", outage);
        outageTableTableView.getItems().setAll(BinFileHandler.loadAll("Outage.bin"));
    }

    @FXML
    public void saveUpdateButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) outageTableTableView.getSelectionModel().getSelectedItem();
        if (selected != null && newStatusComboBox.getValue() != null) {
            String updatedStatus = newStatusComboBox.getValue();
            BinFileHandler.<ServiceDisruption>updateWhere("Outage.bin",
                    sd -> sd.getOutageId() == selected.getOutageId(),
                    sd -> sd.setStatus(updatedStatus));
            outageTableTableView.getItems().setAll(BinFileHandler.loadAll("Outage.bin"));
        }
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }

    @FXML
    public void RestoreOutageButtonOnAction(ActionEvent actionEvent) {

    }
}
