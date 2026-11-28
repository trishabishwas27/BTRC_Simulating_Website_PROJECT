package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class ReopenClosedCaseController
{
    @javafx.fxml.FXML
    private TextField ticketIdTextField;
    @javafx.fxml.FXML
    private TextField citizenNameTextField;
    @javafx.fxml.FXML
    private DatePicker closureDateDatePicker;
    @javafx.fxml.FXML
    private TableView<Object> closedCasesTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> ticketIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> citizenNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> closureDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> previousDeterminationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> closingRemarksTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> reopenReasonComboBox;
    @javafx.fxml.FXML
    private TextField appealDocumentsTextField;
    @javafx.fxml.FXML
    private TextArea justificationNotesTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        reopenReasonComboBox.getItems().addAll("New Citizen Evidence", "Operator Non-Compliance with Settlement", "Procedural Error");
    }

    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {
        ArrayList<Complaint> closedList = new ArrayList<>();
        File f = new File("Complaint.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                Complaint c = (Complaint) ois.readObject();
                if ("Closed".equalsIgnoreCase(c.getStatus())) {
                    closedList.add(c);
                }
            }
        } catch (Exception e) {
            // ফাইল রিডিং শেষ
        }

        String id = ticketIdTextField.getText();
        String name = citizenNameTextField.getText();

        closedCasesTableView.getItems().clear();
        for (Complaint c : closedList) {
            if ((id.isEmpty() || c.getTicketId().equalsIgnoreCase(id)) &&
                    (name.isEmpty() || c.getCitizenName().equalsIgnoreCase(name))) {
                closedCasesTableView.getItems().add(c);
            }
        }
    }

    @javafx.fxml.FXML
    public void reopenCaseButtonOnAction(ActionEvent actionEvent) {
        Complaint selected = (Complaint) closedCasesTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            ticketIdTextField.setText(selected.getTicketId());
            citizenNameTextField.setText(selected.getCitizenName());
        }
    }

    @javafx.fxml.FXML
    public void confirmReopenButtonOnAction(ActionEvent actionEvent) {
        Complaint selected = (Complaint) closedCasesTableView.getSelectionModel().getSelectedItem();
        if (selected != null && reopenReasonComboBox.getValue() != null) {
            selected.setStatus("Reopened");

            ArrayList<Complaint> complaintList = new ArrayList<>();
            File f = new File("Complaint.bin");
            FileInputStream fis = null;
            ObjectInputStream ois = null;

            try {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Complaint c = (Complaint) ois.readObject();
                    if (c.getTicketId().equals(selected.getTicketId())) {
                        c.setStatus("Reopened");
                    }
                    complaintList.add(c);
                }
            } catch (Exception e) {
                // ফাইল রিডিং শেষ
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

            closedCasesTableView.getItems().remove(selected);
            reopenReasonComboBox.setValue(null);
            appealDocumentsTextField.clear();
            justificationNotesTextArea.clear();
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