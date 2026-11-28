package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class ComplaintTicketClosureController
{
    @javafx.fxml.FXML
    private TableView<Object> concludedCasesTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> statusTableColumn;
    @javafx.fxml.FXML
    private Label ticketIdLabel;
    @javafx.fxml.FXML
    private Label finalDeterminationLabel;
    @javafx.fxml.FXML
    private Label investigationSummaryLabel;
    @javafx.fxml.FXML
    private ComboBox<String> closureCategoryComboBox;
    @javafx.fxml.FXML
    private TextArea closingRemarksTextArea;
    @javafx.fxml.FXML
    private CheckBox sendCitizenNotificationCheckBox;

    @javafx.fxml.FXML
    public void initialize() {
        closureCategoryComboBox.getItems().addAll("Resolved in Citizen Favor", "Operator Cleared", "Withdrawn", "Inconclusive");
    }

    @javafx.fxml.FXML
    public void proceedToClosureButtonOnAction(ActionEvent actionEvent) {
        Complaint selected = (Complaint) concludedCasesTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            ticketIdLabel.setText(selected.getTicketId());

            File f = new File("Investigation.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Investigation inv = (Investigation) ois.readObject();
                    if (inv.getTicketId().equals(selected.getTicketId())) {
                        finalDeterminationLabel.setText(inv.getDetermination());
                        investigationSummaryLabel.setText(inv.getFindings());
                    }
                }
            } catch (Exception e) {

            }
        }
    }

    @javafx.fxml.FXML
    public void closeTicketButtonOnAction(ActionEvent actionEvent) {
        String targetTicketId = ticketIdLabel.getText();
        ArrayList<Complaint> complaintList = new ArrayList<>();
        File f = new File("Complaint.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                Complaint c = (Complaint) ois.readObject();
                if (c.getTicketId().equals(targetTicketId)) {
                    c.setStatus("Closed");
                }
                complaintList.add(c);
            }
        } catch (Exception e) {

        }

        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            fos = new FileOutputStream(f);
            oos = new ObjectOutputStream(fos);
            for (Complaint c : complaintList) {
                oos.writeObject(c);
            }
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        concludedCasesTableView.getItems().setAll(complaintList);
        closingRemarksTextArea.clear();
        closureCategoryComboBox.setValue(null);
        sendCitizenNotificationCheckBox.setSelected(false);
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