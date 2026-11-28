package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class RestorationVerificationController
{
    @javafx.fxml.FXML
    private TableView<Object> restoredOutagesTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> areaTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> restorationTimeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> durationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> newComplaintsTableColumn;
    @javafx.fxml.FXML
    private Label verificationSummaryLabel;
    @javafx.fxml.FXML
    private ComboBox<String> verificationOutcomeComboBox;
    @javafx.fxml.FXML
    private TextField finalRootCauseTextField;
    @javafx.fxml.FXML
    private TextArea verificationNotesTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        verificationOutcomeComboBox.getItems().addAll("Verified Restored - Close Outage", "Service Still Degraded - Reopen Outage");
    }

    @javafx.fxml.FXML
    public void verifyCloseButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) restoredOutagesTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            verificationSummaryLabel.setText("Outage ID: " + selected.getOutageId() + " | Operator: " + selected.getOperator() + " | Region: " + selected.getRegion());
        }
    }

    @javafx.fxml.FXML
    public void confirmVerificationButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) restoredOutagesTableView.getSelectionModel().getSelectedItem();
        String outcome = verificationOutcomeComboBox.getValue();

        if (selected != null && outcome != null) {
            String updatedStatus = outcome.equals("Verified Restored - Close Outage") ? "Closed" : "Reopened";
            selected.setStatus(updatedStatus);

            ArrayList<ServiceDisruption> outageList = new ArrayList<>();
            File f = new File("Outage.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    ServiceDisruption sd = (ServiceDisruption) ois.readObject();
                    if (sd.getOutageId() == selected.getOutageId()) {
                        sd.setStatus(updatedStatus);
                    }
                    outageList.add(sd);
                }
            } catch (Exception e) {
                // ফাইল রিডিং শেষ
            }

            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            try {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
                for (ServiceDisruption sd : outageList) {
                    oos.writeObject(sd);
                }
                oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            restoredOutagesTableView.refresh();
            verificationOutcomeComboBox.setValue(null);
            finalRootCauseTextField.clear();
            verificationNotesTextArea.clear();
        }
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