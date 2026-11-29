package Farah_Bushra_2520877.CitizenServiceUser;

import Farah_Bushra_2520877.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.ArrayList;

public class ServiceFeedbackSubmissionViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> serviceTypeComboBox;
    @javafx.fxml.FXML
    private TextField outputLabel;
    @javafx.fxml.FXML
    private ComboBox<String> operatorNameComboBox;
    @javafx.fxml.FXML
    private TextArea feedbackCommentsTextArea;
    @javafx.fxml.FXML
    private TextField feedbackIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> ratingComboBox;

    private ArrayList<ServiceFeedbackSubmission> feedbackList =
            new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        operatorNameComboBox.getItems().addAll(
                "Banglalink", "Grameenphone", "Robi",
                "Airtel", "Teletalk"
        );

        serviceTypeComboBox.getItems().addAll(
                "Internet", "Voice Call", "SMS"
        );

        ratingComboBox.getItems().addAll(
                "1", "2", "3", "4", "5"
        );

        try {

            feedbackList = loadFeedback();
        }
        catch (IOException e) {

            outputLabel.setText("Unable to load feedback.");
        }
    }

    @javafx.fxml.FXML
    public void SubmitFeedbackOnAction(ActionEvent actionEvent) {

        String operatorName = operatorNameComboBox.getValue();
        String serviceType = serviceTypeComboBox.getValue();
        String rating = ratingComboBox.getValue();
        String feedbackComments = feedbackCommentsTextArea.getText();
        String feedbackId = feedbackIdTextField.getText();

        if (operatorName == null
                || serviceType == null
                || rating == null
                || feedbackComments.isEmpty()
                || feedbackId.isEmpty()) {

            outputLabel.setText("Please complete all information.");
            return;
        }

        for (ServiceFeedbackSubmission feedback : feedbackList) {

            if (feedback.getFeedbackId().equals(feedbackId)) {

                outputLabel.setText("Feedback ID already exists.");
                return;
            }
        }

        ServiceFeedbackSubmission feedback =
                new ServiceFeedbackSubmission(
                        operatorName,
                        serviceType,
                        rating,
                        feedbackComments,
                        feedbackId
                );

        try {

            File f;
            FileOutputStream fos;
            ObjectOutputStream oos;

            f = new File("ServiceFeedback.bin");

            if (f.exists()) {

                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {

                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(feedback);
            oos.close();

            feedbackList.add(feedback);

            feedbackIdTextField.setText(feedbackId);

            outputLabel.setText("Feedback Submitted Successfully!");
        }
        catch (Exception e) {

            outputLabel.setText("Feedback Submission Failed.");
        }
    }

    public ArrayList<ServiceFeedbackSubmission> loadFeedback()
            throws IOException {

        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        ServiceFeedbackSubmission feedback;

        ArrayList<ServiceFeedbackSubmission> feedbackRecords =
                new ArrayList<>();

        f = new File("ServiceFeedback.bin");

        if (!f.exists()) {

            return feedbackRecords;
        }

        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);

        try {

            while (true) {

                feedback = (ServiceFeedbackSubmission) ois.readObject();

                feedbackRecords.add(feedback);
            }
        }
        catch (Exception e) {

        }

        ois.close();

        return feedbackRecords;
    }

    @javafx.fxml.FXML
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