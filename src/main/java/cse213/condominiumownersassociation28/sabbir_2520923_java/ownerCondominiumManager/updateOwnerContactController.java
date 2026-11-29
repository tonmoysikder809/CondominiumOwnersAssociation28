package cse213.condominiumownersassociation28.sabbir_2520923_java.ownerCondominiumManager;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Owner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;


public class UpdateOwnerContactController {

    @FXML
    private ComboBox<String> ownerCB;
    @FXML
    private Label currentPhoneLabel;
    @FXML
    private Label currentEmailLabel;
    @FXML
    private TextField newPhoneTF;
    @FXML
    private TextField newEmailTF;
    @FXML
    private Label messageLabel;
    @FXML
    private TableView<Owner> ownerTable;
    @FXML
    private TableColumn<Owner, String> ownerIdTC;
    @FXML
    private TableColumn<Owner, String> nameTC;
    @FXML
    private TableColumn<Owner, String> unitNumberTC;
    @FXML
    private TableColumn<Owner, String> phoneTC;
    @FXML
    private TableColumn<Owner, String> emailTC;

    private final String OWNER_FILE = "BinFiles/Owner.bin";


    @FXML
    public void initialize() {
        ownerIdTC.setCellValueFactory(new PropertyValueFactory<>("ownerId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        unitNumberTC.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        phoneTC.setCellValueFactory(new PropertyValueFactory<>("phone"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));

        loadActiveOwners();
    }


    @FXML
    public void ownerCBOnAction(ActionEvent actionEvent) {
        Owner owner = findOwner(ownerCB.getValue());
        if (owner == null) {
            currentPhoneLabel.setText("-");
            currentEmailLabel.setText("-");
            return;
        }
        currentPhoneLabel.setText(owner.getPhone());
        currentEmailLabel.setText(owner.getEmail());
        newPhoneTF.setText(owner.getPhone());
        newEmailTF.setText(owner.getEmail());
    }

    @FXML
    public void updateButtonOnAction(ActionEvent actionEvent) {
        String selectedOwner = ownerCB.getValue();
        String newPhone = newPhoneTF.getText().trim();
        String newEmail = newEmailTF.getText().trim();

        // Event-3: validation [VL]
        if (selectedOwner == null) {
            messageLabel.setText("Please select an owner.");
            return;
        }
        if (!newPhone.matches("\\d{11}")) {
            messageLabel.setText("Valid 11-digit phone number is required.");
            return;
        }
        if (!newEmail.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
            messageLabel.setText("Valid email address is required.");
            return;
        }


        String ownerId = selectedOwner.split(" - ")[0];
        ArrayList<Owner> ownerList = BinaryFileUtil.readList(OWNER_FILE);
        Owner ownerToUpdate = null;
        for (Owner owner : ownerList) {
            if (owner.getOwnerId().equals(ownerId)) {
                ownerToUpdate = owner;
            }
        }
        if (ownerToUpdate == null || !ownerToUpdate.getStatus().equals("Active")) {
            messageLabel.setText("Update blocked: Selected owner is no longer active");
            loadActiveOwners();
            return;
        }


        ownerToUpdate.setPhone(newPhone);
        ownerToUpdate.setEmail(newEmail);
        BinaryFileUtil.saveList(OWNER_FILE, ownerList);


        loadActiveOwners();
        ownerCB.setValue(selectedOwner);
        currentPhoneLabel.setText(newPhone);
        currentEmailLabel.setText(newEmail);
        messageLabel.setText("Contact updated successfully");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/sabbir_2520923_FXML/ownerCondominiumManager/ManagerDashboardView.fxml",
                "Condominium Manager Dashboard");
    }

    private void loadActiveOwners() {
        ArrayList<Owner> ownerList = BinaryFileUtil.readList(OWNER_FILE);
        ownerCB.getItems().clear();
        ownerTable.getItems().clear();
        for (Owner owner : ownerList) {
            if (owner.getStatus().equals("Active")) {
                ownerCB.getItems().add(owner.getOwnerId() + " - " + owner.getName());
                ownerTable.getItems().add(owner);
            }
        }
    }


    private Owner findOwner(String comboBoxItem) {
        if (comboBoxItem == null) {
            return null;
        }
        String ownerId = comboBoxItem.split(" - ")[0];
        ArrayList<Owner> ownerList = BinaryFileUtil.readList(OWNER_FILE);
        for (Owner owner : ownerList) {
            if (owner.getOwnerId().equals(ownerId)) {
                return owner;
            }
        }
        return null;
    }
}
