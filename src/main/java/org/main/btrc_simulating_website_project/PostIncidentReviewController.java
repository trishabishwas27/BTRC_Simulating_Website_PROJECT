package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;

public class PostIncidentReviewController
{
    @javafx.fxml.FXML
    private TableView<Object> highAndCriticalOutagesTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> areaTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> durationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> rootCauseTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> pirStatusTableColumn;
    @javafx.fxml.FXML
    private Label outageTimelineLabel;
    @javafx.fxml.FXML
    private Label operatorRootCauseAnalysisLabel;
    @javafx.fxml.FXML
    private Label preventiveActionPlanLabel;
    @javafx.fxml.FXML
    private ComboBox<String> reviewStatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> actionAdequacyComboBox;
    @javafx.fxml.FXML
    private DatePicker followUpDeadlineDatePicker;
    @javafx.fxml.FXML
    private TextArea auditRemarksTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        reviewStatusComboBox.getItems().addAll("Approved", "Revision Required");
        actionAdequacyComboBox.getItems().addAll("Adequate", "Partial", "Insufficient");
    }

    @javafx.fxml.FXML
    public void openPostIncidentReviewButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) highAndCriticalOutagesTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            outageTimelineLabel.setText("Outage ID: " + selected.getOutageId() + " (" + selected.getStatus() + ")");
            operatorRootCauseAnalysisLabel.setText("Operator: " + selected.getOperator() + " | Severity: " + selected.getSeverity());
            preventiveActionPlanLabel.setText("Region: " + selected.getRegion());
        }
    }

    @javafx.fxml.FXML
    public void saveReviewButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) highAndCriticalOutagesTableView.getSelectionModel().getSelectedItem();
        if (selected != null && reviewStatusComboBox.getValue() != null) {
            PostIncidentReview review = new PostIncidentReview(
                    selected.getOutageId(),
                    selected.getOperator(),
                    selected.getRegion(),
                    reviewStatusComboBox.getValue(),
                    actionAdequacyComboBox.getValue(),
                    followUpDeadlineDatePicker.getValue(),
                    auditRemarksTextArea.getText()
            );

            File f = null;
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;

            try {
                f = new File("PostIncidentReview.bin");
                if (f.exists()) {
                    fos = new FileOutputStream(f, true);
                    oos = new AppendableObjectOutputStream(fos);
                } else {
                    fos = new FileOutputStream(f);
                    oos = new ObjectOutputStream(fos);
                }
                oos.writeObject(review);
                oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            reviewStatusComboBox.setValue(null);
            actionAdequacyComboBox.setValue(null);
            followUpDeadlineDatePicker.setValue(null);
            auditRemarksTextArea.clear();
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