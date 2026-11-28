package org.main.btrc_simulating_website_project;


import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class CommunicateWithOperatorController
{
    @javafx.fxml.FXML
    private TableView<Object> communicationThreadTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> dateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> typeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> subjectTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> deadlineTableColumn;
    @javafx.fxml.FXML
    private Label ticketIdLabel;
    @javafx.fxml.FXML
    private Label operatorNameLabel;
    @javafx.fxml.FXML
    private ComboBox<String> communicationTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker responseDeadlineDatePicker;
    @javafx.fxml.FXML
    private TextField subjectTextField;
    @javafx.fxml.FXML
    private TextField attachmentsTextField;
    @javafx.fxml.FXML
    private TextArea messageTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        communicationTypeComboBox.getItems().addAll("Information Request", "Response Demand", "Clarification", "Reminder");
    }

    @javafx.fxml.FXML
    public void markReviewedButtonOnAction(ActionEvent actionEvent) {
        Communication selected = (Communication) communicationThreadTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStatus("Reviewed");
            communicationThreadTableView.refresh();
        }
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        communicationTypeComboBox.setValue(null);
        responseDeadlineDatePicker.setValue(null);
        subjectTextField.clear();
        attachmentsTextField.clear();
        messageTextArea.clear();
    }

    @javafx.fxml.FXML
    public void sendCommunicationButtonOnAction(ActionEvent actionEvent) {
        Communication comm = new Communication(
                ticketIdLabel.getText(),
                operatorNameLabel.getText(),
                communicationTypeComboBox.getValue(),
                subjectTextField.getText(),
                messageTextArea.getText(),
                attachmentsTextField.getText(),
                LocalDate.now(),
                responseDeadlineDatePicker.getValue(),
                "Sent"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("Communication.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(comm);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        communicationThreadTableView.getItems().add(comm);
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

