package org.main.btrc_simulating_website_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class AdminManageAccountsViewController {
    @FXML
    private TextField userIdTextField;
    @FXML
    private TextField fullNameTextField;
    @FXML
    private ComboBox<String> userTypeComboBox;
    @FXML
    private ComboBox<String> roleComboBox;
    @FXML
    private ComboBox<String> statusComboBox;
    @FXML
    private TableView<UserAccount> accountTableView;
    @FXML
    private TableColumn<UserAccount, String> userIdColumn;
    @FXML
    private TableColumn<UserAccount, String> fullNameColumn;
    @FXML
    private TableColumn<UserAccount, String> userTypeColumn;
    @FXML
    private TableColumn<UserAccount, String> roleColumn;
    @FXML
    private TableColumn<UserAccount, String> statusColumn;

    private ArrayList<UserAccount> accountList = new ArrayList<UserAccount>();

    @FXML
    public void initialize() {
        userTypeComboBox.getItems().addAll("Employee", "Client");
        roleComboBox.getItems().addAll("System Administrator", "Field Inspector", "Licensing Officer", "Finance Officer", "Call Center Agent", "Operator Representative");
        statusComboBox.getItems().addAll("Active", "Disabled");

        userIdColumn.setCellValueFactory(new PropertyValueFactory<UserAccount, String>("userId"));
        fullNameColumn.setCellValueFactory(new PropertyValueFactory<UserAccount, String>("fullName"));
        userTypeColumn.setCellValueFactory(new PropertyValueFactory<UserAccount, String>("userType"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<UserAccount, String>("role"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<UserAccount, String>("status"));

        File f = new File("UserAccount.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    UserAccount obj = (UserAccount) ois.readObject();
                    accountList.add(obj);
                    accountTableView.getItems().add(obj);
                }
            }
        } catch (Exception e) {
            if (ois != null) {
                try {
                    ois.close();
                } catch (Exception e2) {
                }
            }
        }
    }

    @FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
        if (userIdTextField.getText().isEmpty() || fullNameTextField.getText().isEmpty()
                || userTypeComboBox.getValue() == null || roleComboBox.getValue() == null
                || statusComboBox.getValue() == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill all fields.");
            a.showAndWait();
            return;
        }

        UserAccount newAccount = new UserAccount(
                userIdTextField.getText(),
                fullNameTextField.getText(),
                userTypeComboBox.getValue(),
                roleComboBox.getValue(),
                statusComboBox.getValue()
        );

        try {
            File f = new File("UserAccount.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(newAccount);
            oos.close();

            accountList.add(newAccount);
            accountTableView.getItems().add(newAccount);

            userIdTextField.clear();
            fullNameTextField.clear();
            userTypeComboBox.setValue(null);
            roleComboBox.setValue(null);
            statusComboBox.setValue(null);

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Saved!");
            a.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void updateButtonOnAction(ActionEvent actionEvent) {
        String id = userIdTextField.getText();
        if (id.isEmpty() || fullNameTextField.getText().isEmpty()
                || userTypeComboBox.getValue() == null || roleComboBox.getValue() == null
                || statusComboBox.getValue() == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Enter User ID and all updated fields.");
            a.showAndWait();
            return;
        }

        boolean found = false;
        for (UserAccount item : accountList) {
            if (item.getUserId().equals(id)) {
                item.setFullName(fullNameTextField.getText());
                item.setUserType(userTypeComboBox.getValue());
                item.setRole(roleComboBox.getValue());
                item.setStatus(statusComboBox.getValue());
                found = true;
                break;
            }
        }

        if (!found) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("User ID not found.");
            a.showAndWait();
            return;
        }

        try {
            File f = new File("UserAccount.bin");
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            for (UserAccount item : accountList) {
                oos.writeObject(item);
            }
            oos.close();

            accountTableView.refresh();

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Updated!");
            a.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void backToDashboardOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("SystemAdministratorDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
