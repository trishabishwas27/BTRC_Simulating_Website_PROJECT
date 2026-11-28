package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class OutageHandlingController
{
    @javafx.fxml.FXML
    private TableView<Object> outageTableTableView;
    @javafx.fxml.FXML
    private TableColumn<Object, String> outageIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> operatorTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> areaTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> technologyTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> startTimeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> durationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> usersAffectedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Object, String> severityTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> sourceComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> operatorComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> divisionComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> districtComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> upazilaComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> causeCategoryComboBox;
    @javafx.fxml.FXML
    private CheckBox twoGCheckBox;
    @javafx.fxml.FXML
    private CheckBox threeGCheckBox;
    @javafx.fxml.FXML
    private CheckBox fourGCheckBox;
    @javafx.fxml.FXML
    private CheckBox fiveGCheckBox;
    @javafx.fxml.FXML
    private CheckBox broadbandCheckBox;
    @javafx.fxml.FXML
    private DatePicker startDateDatePicker;
    @javafx.fxml.FXML
    private TextField startTimeTextField;
    @javafx.fxml.FXML
    private TextField estimatedUsersAffectedTextField;
    @javafx.fxml.FXML
    private ComboBox<String> severityComboBox;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private Label currentStatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> newStatusComboBox;
    @javafx.fxml.FXML
    private DatePicker restorationDateDatePicker;
    @javafx.fxml.FXML
    private TextField restorationTimeTextField;
    @javafx.fxml.FXML
    private TextField rootCauseTextField;
    @javafx.fxml.FXML
    private TextField finalUsersAffectedTextField;

    @javafx.fxml.FXML
    public void initialize() {
        sourceComboBox.getItems().addAll("Operator Notification", "Monitoring Data", "Citizen Reports", "Media/Other");
        causeCategoryComboBox.getItems().addAll("Power Failure", "Fiber Cut", "Equipment Failure", "Planned Maintenance", "Natural Disaster", "Unknown");
        severityComboBox.getItems().addAll("Low", "Medium", "High", "Critical");
        newStatusComboBox.getItems().addAll("Ongoing", "Restored", "Closed");
    }

    @javafx.fxml.FXML
    public void logOutageButtonOnAction(ActionEvent actionEvent) {
        sourceComboBox.setValue(null);
        operatorComboBox.setValue(null);
        divisionComboBox.setValue(null);
        districtComboBox.setValue(null);
        upazilaComboBox.setValue(null);
        causeCategoryComboBox.setValue(null);
        twoGCheckBox.setSelected(false);
        threeGCheckBox.setSelected(false);
        fourGCheckBox.setSelected(false);
        fiveGCheckBox.setSelected(false);
        broadbandCheckBox.setSelected(false);
        startDateDatePicker.setValue(null);
        startTimeTextField.clear();
        estimatedUsersAffectedTextField.clear();
        severityComboBox.setValue(null);
        descriptionTextArea.clear();
    }

    @Deprecated
    public void updateRestoreOutageButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) outageTableTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            currentStatusLabel.setText(selected.getStatus());
        }
    }

    @javafx.fxml.FXML
    public void loadRelatedCitizenComplaintsButtonOnAction(ActionEvent actionEvent) {
        String selectedOperator = operatorComboBox.getValue();
        ArrayList<Complaint> relatedComplaints = new ArrayList<>();
        File f = new File("Complaint.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                Complaint c = (Complaint) ois.readObject();
                if (selectedOperator == null || c.getOperator().equals(selectedOperator)) {
                    relatedComplaints.add(c);
                }
            }
        } catch (Exception e) {

        }

        descriptionTextArea.setText("Related Citizen Complaints Found: " + relatedComplaints.size());
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        sourceComboBox.setValue(null);
        operatorComboBox.setValue(null);
        divisionComboBox.setValue(null);
        districtComboBox.setValue(null);
        upazilaComboBox.setValue(null);
        causeCategoryComboBox.setValue(null);
        twoGCheckBox.setSelected(false);
        threeGCheckBox.setSelected(false);
        fourGCheckBox.setSelected(false);
        fiveGCheckBox.setSelected(false);
        broadbandCheckBox.setSelected(false);
        startDateDatePicker.setValue(null);
        startTimeTextField.clear();
        estimatedUsersAffectedTextField.clear();
        severityComboBox.setValue(null);
        descriptionTextArea.clear();
    }

    @javafx.fxml.FXML
    public void saveOutageButtonOnAction(ActionEvent actionEvent) {
        int newOutageId = outageTableTableView.getItems().size() + 101;
        String area = (districtComboBox.getValue() != null) ? districtComboBox.getValue() : divisionComboBox.getValue();

        ServiceDisruption outage = new ServiceDisruption(
                newOutageId,
                area,
                operatorComboBox.getValue(),
                severityComboBox.getValue(),
                "Ongoing"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            f = new File("Outage.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(outage);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        outageTableTableView.getItems().add(outage);
    }

    @javafx.fxml.FXML
    public void saveUpdateButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) outageTableTableView.getSelectionModel().getSelectedItem();
        if (selected != null && newStatusComboBox.getValue() != null) {
            String updatedStatus = newStatusComboBox.getValue();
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

            outageTableTableView.refresh();
            restorationDateDatePicker.setValue(null);
            restorationTimeTextField.clear();
            rootCauseTextField.clear();
            finalUsersAffectedTextField.clear();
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

    @javafx.fxml.FXML
    public void RestoreOutageButtonOnAction(ActionEvent actionEvent) {
        ServiceDisruption selected = (ServiceDisruption) outageTableTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            currentStatusLabel.setText(selected.getStatus());
        }
    }
}