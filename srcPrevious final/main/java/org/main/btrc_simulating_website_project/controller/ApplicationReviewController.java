package org.main.btrc_simulating_website_project.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import org.main.btrc_simulating_website_project.model.ApplicationStatus;
import org.main.btrc_simulating_website_project.model.BackgroundRecord;
import org.main.btrc_simulating_website_project.model.Operator;
import org.main.btrc_simulating_website_project.service.LicensingService;
import org.main.btrc_simulating_website_project.service.OperationResult;
import org.main.btrc_simulating_website_project.service.Stores;

/** User-7 Goal-1: Review License Application and Issue License (New Application). */
public class ApplicationReviewController extends LicenseReviewController {

    @FXML private Label emailLabel;
    @FXML private Label phoneLabel;
    @FXML private Label addressLabel;
    @FXML private Label requestedCategoryLabel;
    @FXML private Label backgroundLabel;
    @FXML private ComboBox<String> categoryComboBox;
    @FXML private Button issueLicenseButton;

    @Override
    protected void setupSpecific() {
        categoryComboBox.getItems().addAll(LicensingService.LICENSE_CATEGORIES);
        issueLicenseButton.setVisible(false);
        issueLicenseButton.setManaged(false);
    }

    @Override
    protected String getSelectedCategory() {
        return categoryComboBox.getValue();
    }

    @Override
    protected void showSpecificDetails(boolean assignedToMe) {
        Operator operator = Stores.findOperator(application.getOperatorId());
        emailLabel.setText(operator == null ? "-" : operator.getEmail());
        phoneLabel.setText(operator == null ? "-" : operator.getPhone());
        addressLabel.setText(operator == null ? "-" : operator.getAddress());
        requestedCategoryLabel.setText(Formats.text(application.getProposedCategory()));

        BackgroundRecord background = service.getBackground(application.getOperatorId());
        if (background == null) {
            backgroundLabel.setText("No background record (U4-10) found.");
        } else {
            backgroundLabel.setText((background.isComplete() ? "COMPLETE" : "INCOMPLETE") + " - "
                    + background.getSummary());
        }

        String proposed = application.getProposedCategory();
        categoryComboBox.setValue(proposed != null && categoryComboBox.getItems().contains(proposed) ? proposed : null);
        categoryComboBox.setDisable(!assignedToMe);

        boolean approved = application.getStatus() == ApplicationStatus.APPROVED;
        issueLicenseButton.setVisible(approved);
        issueLicenseButton.setManaged(approved);
        if (application.getStatus() == ApplicationStatus.ISSUED) {
            resultLabel.setText("License issued: " + application.getIssuedLicenseNumber());
        }
    }

    @FXML
    private void onIssueLicense() {
        if (!AlertHelper.confirm("Issue License",
                "Issue a license to " + Stores.operatorName(application.getOperatorId()) + " for category "
                        + application.getProposedCategory() + "?")) {
            return;
        }
        OperationResult result = service.issueLicense(application.getRequestId(), loadedVersion);
        if (!result.isSuccess()) {
            AlertHelper.warning("License not issued", result.getMessage());
            loadRequest(application.getRequestId());
            return;
        }
        AlertHelper.info("License issued", result.getMessage());
        loadRequest(application.getRequestId());
        resultLabel.setText(result.getMessage());
    }
}
