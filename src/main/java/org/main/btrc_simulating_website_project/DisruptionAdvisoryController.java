package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DisruptionAdvisoryController {

    @FXML
    private TableView<Object> advisoryManagementTableView;
    @FXML
    private TableColumn<Object, String> advisoryIdTableColumn;
    @FXML
    private TableColumn<Object, String> linkedOutageIdTableColumn;
    @FXML
    private TableColumn<Object, String> audienceTableColumn;
    @FXML
    private TableColumn<Object, String> operatorTableColumn;
    @FXML
    private TableColumn<Object, String> regionTableColumn;
    @FXML
    private TableColumn<Object, String> statusTableColumn;
    @FXML
    private TableColumn<Object, String> publishedTimeTableColumn;
    @FXML
    private TextField linkedOutageIdTextField;
    @FXML
    private Label operatorNameLabel;
    @FXML
    private Label affectedAreaLabel;
    @FXML
    private Label technologyLabel;
    @FXML
    private ComboBox<String> targetAudienceComboBox;
    @FXML
    private TextField advisoryTitleTextField;
    @FXML
    private TextField affectedServicesTextField;
    @FXML
    private DatePicker expectedRestorationDatePicker;
    @FXML
    private TextArea advisoryMessageTextArea;

    @FXML
    public void initialize() {
        targetAudienceComboBox.getItems().addAll("Telecom Operator Directive", "Public Citizen Alert", "Both");
        advisoryManagementTableView.getItems().setAll(BinFileHandler.loadAll("DisruptionAdvisory.bin"));
    }

    @FXML
    public void issueNewAdvisoryButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void loadOutageDetailsButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void publishAdvisoryButtonOnAction(ActionEvent actionEvent) {
        String advId = "ADV-" + (BinFileHandler.loadAll("DisruptionAdvisory.bin").size() + 101);
        String timeNow = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"));
        DisruptionAdvisory adv = new DisruptionAdvisory(
                advId,
                linkedOutageIdTextField.getText(),
                targetAudienceComboBox.getValue(),
                operatorNameLabel.getText(),
                affectedAreaLabel.getText(),
                technologyLabel.getText(),
                advisoryTitleTextField.getText(),
                affectedServicesTextField.getText(),
                expectedRestorationDatePicker.getValue(),
                advisoryMessageTextArea.getText(),
                "Published",
                timeNow
        );
        BinFileHandler.save("DisruptionAdvisory.bin", adv);
        advisoryManagementTableView.getItems().setAll(BinFileHandler.loadAll("DisruptionAdvisory.bin"));
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitcher.switchScene(actionEvent, "ServiceDisruptionOfficerDashboard.fxml");
    }
}
