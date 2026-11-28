package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DisruptionAdvisoryController
{
    @javafx.fxml.FXML
    private TableView<Object> advisoryManagementTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> advisoryIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> linkedOutageIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> audienceTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> regionTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> publishedTimeTableColumn;
    @javafx.fxml.FXML
    private TextField linkedOutageIdTextField;
    @javafx.fxml.FXML
    private Label operatorNameLabel;
    @javafx.fxml.FXML
    private Label affectedAreaLabel;
    @javafx.fxml.FXML
    private Label technologyLabel;
    @javafx.fxml.FXML
    private ComboBox<String> targetAudienceComboBox;
    @javafx.fxml.FXML
    private TextField advisoryTitleTextField;
    @javafx.fxml.FXML
    private TextField affectedServicesTextField;
    @javafx.fxml.FXML
    private DatePicker expectedRestorationDatePicker;
    @javafx.fxml.FXML
    private TextArea advisoryMessageTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        targetAudienceComboBox.getItems().addAll("Telecom Operator Directive", "Public Citizen Alert", "Both");
    }

    @javafx.fxml.FXML
    public void issueNewAdvisoryButtonOnAction(ActionEvent actionEvent) {
        linkedOutageIdTextField.clear();
        operatorNameLabel.setText("");
        affectedAreaLabel.setText("");
        technologyLabel.setText("");
        targetAudienceComboBox.setValue(null);
        advisoryTitleTextField.clear();
        affectedServicesTextField.clear();
        expectedRestorationDatePicker.setValue(null);
        advisoryMessageTextArea.clear();
    }

    @javafx.fxml.FXML
    public void loadOutageDetailsButtonOnAction(ActionEvent actionEvent) {
        String searchId = linkedOutageIdTextField.getText();
        File f = new File("Outage.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                ServiceDisruption sd = (ServiceDisruption) ois.readObject();
                if (String.valueOf(sd.getOutageId()).equals(searchId)) {
                    operatorNameLabel.setText(sd.getOperator());
                    affectedAreaLabel.setText(sd.getRegion());
                    technologyLabel.setText(sd.getSeverity());
                }
            }
        } catch (Exception e) {

        }
    }

    @javafx.fxml.FXML
    public void publishAdvisoryButtonOnAction(ActionEvent actionEvent) {
        String advId = "ADV-" + (advisoryManagementTableView.getItems().size() + 101);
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

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("DisruptionAdvisory.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(adv);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        advisoryManagementTableView.getItems().add(adv);
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ServiceDisruptionOfficerDashboard.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }

}