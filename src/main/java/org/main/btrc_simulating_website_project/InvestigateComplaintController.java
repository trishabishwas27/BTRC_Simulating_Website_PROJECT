package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class InvestigateComplaintController
{
    @javafx.fxml.FXML
    private Label ticketIdLabel;
    @javafx.fxml.FXML
    private Label citizenNameLabel;
    @javafx.fxml.FXML
    private Label operatorLabel;
    @javafx.fxml.FXML
    private Label categoryLabel;
    @javafx.fxml.FXML
    private TextArea findingsTextArea;
    @javafx.fxml.FXML
    private CheckBox callLogsCheckBox;
    @javafx.fxml.FXML
    private CheckBox billsCheckBox;
    @javafx.fxml.FXML
    private CheckBox networkDataCheckBox;
    @javafx.fxml.FXML
    private CheckBox operatorRecordsCheckBox;
    @javafx.fxml.FXML
    private CheckBox citizenAttachmentsCheckBox;
    @javafx.fxml.FXML
    private ComboBox<String> determinationComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> recommendedActionComboBox;
    @javafx.fxml.FXML
    private TextField attachmentsTextField;

    @javafx.fxml.FXML
    public void initialize() {
        determinationComboBox.getItems().addAll("Operator at Fault", "Not at Fault", "Inconclusive");
        recommendedActionComboBox.getItems().addAll("Issue Warning", "Mediation", "Refer for Field Inspection", "No Action");
    }


    public void receiveValFromOutside(Complaint c) {
        ticketIdLabel.setText(String.valueOf(c.getTicketId()));
        citizenNameLabel.setText(c.getCitizenName());
        operatorLabel.setText(c.getOperator());
        categoryLabel.setText(c.getCategory());
    }

    @javafx.fxml.FXML
    public void viewNetworkOutageDataButtonOnAction(ActionEvent actionEvent) {
        ArrayList<ServiceDisruption> outageList = new ArrayList<ServiceDisruption>();
        File f = new File("Outage.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                ServiceDisruption o = (ServiceDisruption) ois.readObject();
                outageList.add(o);
            }
        } catch (Exception e) {

            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        if (outageList.isEmpty()) {
            a.setContentText("No network outage records found.");
        } else {
            String text = "";
            for (ServiceDisruption o : outageList) {
                text += o.toString() + "\n";
            }
            a.setHeaderText("Outage records: " + outageList.size());
            a.setContentText(text);
        }
        a.showAndWait();
    }

    @javafx.fxml.FXML
    public void saveDraftButtonOnAction(ActionEvent actionEvent) {
        saveToFile("InvestigationDraft.bin");
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        findingsTextArea.clear();
        attachmentsTextField.clear();
        callLogsCheckBox.setSelected(false);
        billsCheckBox.setSelected(false);
        networkDataCheckBox.setSelected(false);
        operatorRecordsCheckBox.setSelected(false);
        citizenAttachmentsCheckBox.setSelected(false);
        determinationComboBox.setValue(null);
        recommendedActionComboBox.setValue(null);
    }

    @javafx.fxml.FXML
    public void submitFindingsButtonOnAction(ActionEvent actionEvent) {
        if (determinationComboBox.getValue() == null
                || recommendedActionComboBox.getValue() == null
                || findingsTextArea.getText().isEmpty()) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill findings, determination and recommended action.");
            a.showAndWait();
            return;
        }
        saveToFile("Investigation.bin");
    }


    private void saveToFile(String fileName) {
        String evidence = "";
        if (callLogsCheckBox.isSelected()) {
            evidence += "Call Logs, ";
        }
        if (billsCheckBox.isSelected()) {
            evidence += "Bills, ";
        }
        if (networkDataCheckBox.isSelected()) {
            evidence += "Network Data, ";
        }
        if (operatorRecordsCheckBox.isSelected()) {
            evidence += "Operator Records, ";
        }
        if (citizenAttachmentsCheckBox.isSelected()) {
            evidence += "Citizen Attachments, ";
        }

        Investigation inv = new Investigation(
                ticketIdLabel.getText(),
                findingsTextArea.getText(),
                evidence,
                determinationComboBox.getValue(),
                recommendedActionComboBox.getValue(),
                attachmentsTextField.getText());

        File f = new File(fileName);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(inv);
            oos.close();

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Saved successfully.");
            a.showAndWait();
            cancelButtonOnAction(null);
        } catch (IOException e) {
            e.printStackTrace();
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not save the file.");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader anFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ComplaintInvestigationOfficerDashboard.fxml"));
        Scene nextScene = new Scene(anFxmlLoader.load());
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.setScene(nextScene);
        currentStage.show();
    }
}
