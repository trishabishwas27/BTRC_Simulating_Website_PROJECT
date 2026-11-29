package Farah_Bushra_2520877.CitizenServiceUser;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;

public class VerifyRegisteredSIMInformationViewController
{
    @FXML
    private TextField reportIdTextField;
    @FXML
    private Label outputLabel;
    @FXML
    private TextField nidNumberTextField;
    @FXML
    private TextField reportStatusTextField;
    @FXML
    private TextArea reportReasonTextArea;
    @FXML
    private TextField operatorNameTextField;
    @FXML
    private ComboBox<String> mobileNumberComboBox;
    @FXML
    private TableView<VerifyRegisteredSIMInformation> tableViewSim;
    @FXML
    private TableColumn<VerifyRegisteredSIMInformation, String> mobileNoTableCol;
    @FXML
    private TableColumn<VerifyRegisteredSIMInformation, String> operatorNameTableCol;
    @FXML
    private TableColumn<VerifyRegisteredSIMInformation, String> reportStatusTableCol;

    private ArrayList<VerifyRegisteredSIMInformation> simList =
            new ArrayList<>();

    private ArrayList<VerifyRegisteredSIMInformation> reportList =
            new ArrayList<>();

    private String checkedNid;

    @FXML
    public void initialize() {

        mobileNoTableCol.setCellValueFactory(
                new PropertyValueFactory<>("mobileNumber")
        );

        operatorNameTableCol.setCellValueFactory(
                new PropertyValueFactory<>("operatorName")
        );

        reportStatusTableCol.setCellValueFactory(
                new PropertyValueFactory<>("reportStatus")
        );

        simList.add(new VerifyRegisteredSIMInformation(
                "1234567890123",
                "01712345678",
                "Grameenphone",
                "",
                "",
                "Not Reported"
        ));

        simList.add(new VerifyRegisteredSIMInformation(
                "1234567890123",
                "01812345678",
                "Robi",
                "",
                "",
                "Not Reported"
        ));

        try {

            reportList = loadReports();

            for (VerifyRegisteredSIMInformation report : reportList) {

                for (VerifyRegisteredSIMInformation sim : simList) {

                    if (sim.getNidNumber().equals(report.getNidNumber())
                            && sim.getMobileNumber().equals(report.getMobileNumber())) {

                        sim.setReportStatus(report.getReportStatus());
                    }
                }
            }
        }
        catch (IOException e) {

            outputLabel.setText("Unable to load saved reports.");
        }
    }

    @FXML
    public void CheckSIMOnAction(ActionEvent actionEvent) {

        checkedNid = null;

        tableViewSim.getItems().clear();
        mobileNumberComboBox.getItems().clear();
        mobileNumberComboBox.setValue(null);

        operatorNameTextField.clear();
        reportIdTextField.clear();
        reportStatusTextField.clear();
        reportReasonTextArea.clear();

        String nid = nidNumberTextField.getText();

        if (nid.isEmpty()) {

            outputLabel.setText("Please enter NID number.");
            return;
        }

        if (nid.length() != 10
                && nid.length() != 13
                && nid.length() != 17) {

            outputLabel.setText("NID must contain 10, 13 or 17 digits.");
            return;
        }

        for (VerifyRegisteredSIMInformation sim : simList) {

            if (sim.getNidNumber().equals(nid)) {

                mobileNumberComboBox.getItems().add(
                        sim.getMobileNumber()
                );

                tableViewSim.getItems().add(sim);
            }
        }

        if (tableViewSim.getItems().isEmpty()) {

            outputLabel.setText("No SIM information found.");
        }
        else {

            checkedNid = nid;
            outputLabel.setText("SIM information found.");
        }
    }

    @FXML
    public void SubmitReportOnAction(ActionEvent actionEvent) {

        String nid = nidNumberTextField.getText();
        String mobileNumber = mobileNumberComboBox.getValue();
        String reportReason = reportReasonTextArea.getText();

        if (!nid.equals(checkedNid)) {

            outputLabel.setText("Please check SIM information first.");
            return;
        }

        if (mobileNumber == null) {

            outputLabel.setText("Please select a mobile number.");
            return;
        }

        if (reportReason.isEmpty()) {

            outputLabel.setText("Please enter report reason.");
            return;
        }

        for (VerifyRegisteredSIMInformation sim : simList) {

            if (sim.getNidNumber().equals(nid)
                    && sim.getMobileNumber().equals(mobileNumber)) {

                String reportId = "" + (reportList.size() + 1);

                VerifyRegisteredSIMInformation report =
                        new VerifyRegisteredSIMInformation(
                                nid,
                                mobileNumber,
                                sim.getOperatorName(),
                                reportId,
                                reportReason,
                                "Submitted"
                        );

                try {

                    File f;
                    FileOutputStream fos;
                    ObjectOutputStream oos;

                    f = new File("SIMReport.bin");

                    if (f.exists() && f.length() > 0) {

                        fos = new FileOutputStream(f, true);
                        oos = new AppendableObjectOutputStream(fos);
                    }
                    else {

                        fos = new FileOutputStream(f);
                        oos = new ObjectOutputStream(fos);
                    }

                    oos.writeObject(report);
                    oos.close();

                    reportList.add(report);

                    sim.setReportStatus("Submitted");

                    tableViewSim.getItems().clear();

                    for (VerifyRegisteredSIMInformation s : simList) {

                        if (s.getNidNumber().equals(nid)) {

                            tableViewSim.getItems().add(s);
                        }
                    }

                    operatorNameTextField.setText(
                            sim.getOperatorName()
                    );

                    reportIdTextField.setText(reportId);
                    reportStatusTextField.setText("Submitted");

                    outputLabel.setText(
                            "Report Submitted Successfully"
                    );

                    reportReasonTextArea.clear();
                }
                catch (Exception e) {

                    outputLabel.setText("Report Submission Failed");
                }

                return;
            }
        }

        outputLabel.setText("SIM information not found.");
    }

    public ArrayList<VerifyRegisteredSIMInformation> loadReports()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        VerifyRegisteredSIMInformation report;

        ArrayList<VerifyRegisteredSIMInformation> reports =
                new ArrayList<>();

        f = new File("SIMReport.bin");

        if (!f.exists() || f.length() == 0) {

            return reports;
        }

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                report =
                        (VerifyRegisteredSIMInformation) ois.readObject();

                reports.add(report);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return reports;
    }

    @FXML
    public void BackToDashboardOnAction(ActionEvent actionEvent) {

        try {

            Helper.newWindow(
                    "/org/main/btrc_simulating_website_project/Farah_Bushra_2520877/CitizenServiceUserView/CitizenServiceUserView.fxml",
                    "Citizen Service User Dashboard"
            );
        }
        catch (IOException e) {

            outputLabel.setText("Unable to open dashboard.");
        }
    }
}