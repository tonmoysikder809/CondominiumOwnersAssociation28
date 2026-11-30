package cse213.condominiumownersassociation28.Sabbir_2520923.OwnerCondominiumManager.Controller;

import cse213.condominiumownersassociation28.Shared.User;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Owner;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.OwnerCondominiumManager;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;


public class CreateUserAccountController {

    @FXML
    private ComboBox<String> roleCB;
    @FXML
    private ComboBox<String> linkedOwnerCB;
    @FXML
    private TextField fullNameTF;
    @FXML
    private TextField emailTF;
    @FXML
    private TextField phoneTF;
    @FXML
    private TextField temporaryPasswordTF;
    @FXML
    private Label messageLabel;
    @FXML
    private TableView<User> userTable;
    @FXML
    private TableColumn<User, String> userIdTC;
    @FXML
    private TableColumn<User, String> fullNameTC;
    @FXML
    private TableColumn<User, String> roleTC;
    @FXML
    private TableColumn<User, String> statusTC;

    private final String USER_FILE = "BinFiles/User.bin";


    @FXML
    public void initialize() {
        userIdTC.setCellValueFactory(new PropertyValueFactory<>("userId"));
        fullNameTC.setCellValueFactory(new PropertyValueFactory<>("username"));
        roleTC.setCellValueFactory(new PropertyValueFactory<>("role"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        roleCB.getItems().addAll("Facility Manager", "Receptionist", "Finance Officer", "Maintenance Officer", "Unit Owner");
        linkedOwnerCB.setDisable(true);

        loadOwnersWithoutAccount();
        loadUserTable();
    }


    @FXML
    public void roleCBOnAction(ActionEvent actionEvent) {
        boolean isUnitOwner = "Unit Owner".equals(roleCB.getValue());
        linkedOwnerCB.setDisable(!isUnitOwner);
        fullNameTF.setEditable(true);
        emailTF.setEditable(true);
        phoneTF.setEditable(true);
        if (!isUnitOwner) {
            linkedOwnerCB.setValue(null);
        }
    }


    @FXML
    public void linkedOwnerCBOnAction(ActionEvent actionEvent) {
        String selected = linkedOwnerCB.getValue();
        if (selected == null) {
            return;
        }
        String ownerId = selected.split(" - ")[0];
        ArrayList<Owner> ownerList = BinaryFileUtil.readList("BinFiles/Owner.bin");
        for (Owner owner : ownerList) {
            if (owner.getOwnerId().equals(ownerId)) {
                fullNameTF.setText(owner.getName());
                emailTF.setText(owner.getEmail());
                phoneTF.setText(owner.getPhone());
            }
        }
        fullNameTF.setEditable(false);
        emailTF.setEditable(false);
        phoneTF.setEditable(false);
    }

    @FXML
    public void createAccountButtonOnAction(ActionEvent actionEvent) {
        String role = roleCB.getValue();
        String linkedOwner = linkedOwnerCB.getValue();
        String fullName = fullNameTF.getText().trim();
        String email = emailTF.getText().trim();
        String phone = phoneTF.getText().trim();
        String temporaryPassword = temporaryPasswordTF.getText();

        // Event-3: validation [VL]
        if (role == null) {
            messageLabel.setText("Please select a role.");
            return;
        }
        if (role.equals("Unit Owner") && linkedOwner == null) {
            messageLabel.setText("Please select the owner for this account.");
            return;
        }
        if (!fullName.matches("[A-Za-z ]{3,60}")) {
            messageLabel.setText("Full name is required.");
            return;
        }
        if (!email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
            messageLabel.setText("Valid email address is required.");
            return;
        }
        if (!phone.matches("\\d{11}")) {
            messageLabel.setText("Valid 11-digit phone number is required.");
            return;
        }
        if (temporaryPassword.length() < 6 || temporaryPassword.length() > 30) {
            messageLabel.setText("Temporary password must be 6 to 30 characters.");
            return;
        }

        String linkedOwnerId = "";
        if (role.equals("Unit Owner")) {
            linkedOwnerId = linkedOwner.split(" - ")[0];
        }


        OwnerCondominiumManager manager = (OwnerCondominiumManager) SessionManager.getCurrentUser();
        User newUser = manager.createUserAccount(role, linkedOwnerId, fullName, email, phone, temporaryPassword);

        if (newUser == null) {
            messageLabel.setText("An account with this email already exists or the owner already has an account");
            return;
        }


        loadOwnersWithoutAccount();
        loadUserTable();
        clearFields();
        messageLabel.setText("User account created successfully. User ID: " + newUser.getUserId());
    }

    @FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        clearFields();
        messageLabel.setText("");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/ManagerDashboardView.fxml",
                "Condominium Manager Dashboard");
    }


    private void loadOwnersWithoutAccount() {
        ArrayList<Owner> ownerList = BinaryFileUtil.readList("BinFiles/Owner.bin");
        ArrayList<User> userList = BinaryFileUtil.readList(USER_FILE);
        linkedOwnerCB.getItems().clear();

        for (Owner owner : ownerList) {
            if (!owner.getStatus().equals("Active")) {
                continue;
            }
            boolean hasAccount = false;
            for (User user : userList) {
                if (user instanceof UnitOwner && ((UnitOwner) user).getOwnerId().equals(owner.getOwnerId())) {
                    hasAccount = true;
                }
            }
            if (!hasAccount) {
                linkedOwnerCB.getItems().add(owner.getOwnerId() + " - " + owner.getName());
            }
        }
    }

    private void loadUserTable() {
        ArrayList<User> userList = BinaryFileUtil.readList(USER_FILE);
        userTable.getItems().clear();
        userTable.getItems().addAll(userList);
    }

    private void clearFields() {
        roleCB.setValue(null);
        linkedOwnerCB.setValue(null);
        linkedOwnerCB.setDisable(true);
        fullNameTF.clear();
        emailTF.clear();
        phoneTF.clear();
        temporaryPasswordTF.clear();
        fullNameTF.setEditable(true);
        emailTF.setEditable(true);
        phoneTF.setEditable(true);
    }
}
