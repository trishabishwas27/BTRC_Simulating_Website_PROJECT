package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class ComplaintAnalyticsController
{
    @javafx.fxml.FXML
    private Label totalComplaintsLabel;
    @javafx.fxml.FXML
    private Label avgResolutionTimeLabel;
    @javafx.fxml.FXML
    private Label operatorFaultRateLabel;
    @javafx.fxml.FXML
    private DatePicker startDateDatePicker;
    @javafx.fxml.FXML
    private DatePicker endDateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> telecomOperatorComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> complaintCategoryComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> ticketStatusComboBox;
    @javafx.fxml.FXML
    private TableView<Object> summaryMetricsTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> categoryTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> totalComplaintsTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> slaComplianceTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> faultPercentageTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> exportFormatComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        exportFormatComboBox.getItems().addAll("PDF", "CSV");
    }

    @javafx.fxml.FXML
    public void generateAnalyticsButtonOnAction(ActionEvent actionEvent) {
        ArrayList<Complaint> complaintList = new ArrayList<>();
        File f = new File("Complaint.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                Complaint c = (Complaint) ois.readObject();
                complaintList.add(c);
            }
        } catch (Exception e) {

        }

        String op = telecomOperatorComboBox.getValue();
        String cat = complaintCategoryComboBox.getValue();

        int count = 0;
        for (Complaint c : complaintList) {
            if ((op == null || c.getOperator().equals(op)) &&
                    (cat == null || c.getCategory().equals(cat))) {
                count++;
            }
        }

        totalComplaintsLabel.setText(String.valueOf(count));
        avgResolutionTimeLabel.setText("24 Hours");
        operatorFaultRateLabel.setText(complaintList.isEmpty() ? "0%" : (count * 100 / complaintList.size()) + "%");

        summaryMetricsTableView.getItems().clear();
        if (count > 0) {
            summaryMetricsTableView.getItems().add(new AnalyticsSummary(
                    op != null ? op : "All",
                    cat != null ? cat : "All",
                    count,
                    "90%",
                    (count * 100 / complaintList.size()) + "%"
            ));
        }
    }

    @javafx.fxml.FXML
    public void exportReportButtonOnAction(ActionEvent actionEvent) {
        String format = exportFormatComboBox.getValue();
        if (format != null) {
            try {
                FileWriter fw = new FileWriter("AnalyticsReport." + format.toLowerCase());
                fw.write("Total Complaints: " + totalComplaintsLabel.getText() + "\n");
                fw.write("Avg Resolution Time: " + avgResolutionTimeLabel.getText() + "\n");
                fw.write("Operator Fault Rate: " + operatorFaultRateLabel.getText() + "\n");
                fw.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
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