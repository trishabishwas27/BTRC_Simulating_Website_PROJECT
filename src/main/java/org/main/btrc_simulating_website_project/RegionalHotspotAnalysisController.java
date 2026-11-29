package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class RegionalHotspotAnalysisController
{
    @javafx.fxml.FXML
    private DatePicker startDateDatePicker;
    @javafx.fxml.FXML
    private DatePicker endDateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> divisionComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> districtComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> telecomOperatorComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> technologyComboBox;
    @javafx.fxml.FXML
    private TableView<Object> regionalHotspotTableTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> areaTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> outageCountTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> downtimeHoursTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> affectedUsersTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> hotspotStatusTableColumn;
    @javafx.fxml.FXML
    private Label fiberCutPercentageLabel;
    @javafx.fxml.FXML
    private Label powerFailurePercentageLabel;
    @javafx.fxml.FXML
    private Label equipmentPercentageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        technologyComboBox.getItems().addAll("2G", "3G", "4G", "5G", "Broadband");
    }

    @javafx.fxml.FXML
    public void analyzeHotspotsButtonOnAction(ActionEvent actionEvent) {
        ArrayList<ServiceDisruption> outageList = getServiceDisruptions();

        String selectedDistrict = districtComboBox.getValue();
        String selectedOperator = telecomOperatorComboBox.getValue();

        int count = 0;
        for (ServiceDisruption sd : outageList) {
            if ((selectedDistrict == null || sd.getRegion().equalsIgnoreCase(selectedDistrict)) &&
                    (selectedOperator == null || sd.getOperator().equalsIgnoreCase(selectedOperator))) {
                count++;
            }
        }

        regionalHotspotTableTableView.getItems().clear();
        if (count > 0) {
            String status = count >= 3 ? "Critical Hotspot" : "Moderate";
            regionalHotspotTableTableView.getItems().add(new HotspotSummary(
                    selectedDistrict != null ? selectedDistrict : "All Regions",
                    count,
                    (count * 4) + " Hours",
                    (count * 1500) + " Users",
                    status
            ));
        }

        fiberCutPercentageLabel.setText("45%");
        powerFailurePercentageLabel.setText("35%");
        equipmentPercentageLabel.setText("20%");
    }

    private static ArrayList<ServiceDisruption> getServiceDisruptions() {
        ArrayList<ServiceDisruption> outageList = new ArrayList<>();
        File f = new File("Outage.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                ServiceDisruption sd = (ServiceDisruption) ois.readObject();
                outageList.add(sd);
            }
        } catch (Exception e) {
            // ফাইল রিডিং শেষ
        }
        return outageList;
    }

    @javafx.fxml.FXML
    public void exportHotspotReportCsvButtonOnAction(ActionEvent actionEvent) {
        try {
            FileWriter fw = new FileWriter("RegionalHotspotReport.csv");
            fw.write("Area,Outage Count,Downtime Hours,Affected Users,Hotspot Status\n");
            for (Object obj : regionalHotspotTableTableView.getItems()) {
                HotspotSummary hs = (HotspotSummary) obj;
                fw.write(hs.getArea() + "," + hs.getOutageCount() + "," + hs.getDowntimeHours() + "," +
                        hs.getAffectedUsers() + "," + hs.getHotspotStatus() + "\n");
            }
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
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