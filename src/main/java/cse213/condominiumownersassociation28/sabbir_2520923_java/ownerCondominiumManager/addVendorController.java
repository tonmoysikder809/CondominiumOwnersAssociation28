package cse213.condominiumownersassociation28.sabbir_2520923_java.ownerCondominiumManager;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Vendor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

// User-1, Goal-7: Add Vendor
public class AddVendorController {

    @FXML
    private TextField companyNameTF;
    @FXML
    private TextField contactPersonTF;
    @FXML
    private TextField phoneTF;
    @FXML
    private TextField emailTF;
    @FXML
    private Label messageLabel;
    @FXML
    private TableView<Vendor> vendorTable;
    @FXML
    private TableColumn<Vendor, String> vendorIdTC;
    @FXML
    private TableColumn<Vendor, String> companyNameTC;
    @FXML
    private TableColumn<Vendor, String> contactPersonTC;
    @FXML
    private TableColumn<Vendor, String> phoneTC;
    @FXML
    private TableColumn<Vendor, String> emailTC;
    @FXML
    private TableColumn<Vendor, String> statusTC;

    private final String VENDOR_FILE = "BinFiles/Vendor.bin";


    @FXML
    public void initialize() {
        vendorIdTC.setCellValueFactory(new PropertyValueFactory<>("vendorId"));
        companyNameTC.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        contactPersonTC.setCellValueFactory(new PropertyValueFactory<>("contactPerson"));
        phoneTC.setCellValueFactory(new PropertyValueFactory<>("phone"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadVendorTable();
    }

    @FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
        String companyName = companyNameTF.getText().trim();
        String contactPerson = contactPersonTF.getText().trim();
        String phone = phoneTF.getText().trim();
        String email = emailTF.getText().trim();


        if (companyName.length() < 2 || companyName.length() > 60) {
            messageLabel.setText("Company Name is required.");
            return;
        }
        if (!contactPerson.matches("[A-Za-z ]{3,50}")) {
            messageLabel.setText("Contact Person is required.");
            return;
        }
        if (!phone.matches("\\d{11}")) {
            messageLabel.setText("Valid 11-digit phone number is required.");
            return;
        }
        if (!email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
            messageLabel.setText("Valid email address is required.");
            return;
        }


        ArrayList<Vendor> vendorList = BinaryFileUtil.readList(VENDOR_FILE);
        for (Vendor vendor : vendorList) {
            if (vendor.getCompanyName().trim().equalsIgnoreCase(companyName)) {
                messageLabel.setText("Vendor with this Company Name already exists");
                return;
            }
        }


        String vendorId = String.format("VND-%03d", vendorList.size() + 1);
        Vendor newVendor = new Vendor(vendorId, companyName, contactPerson, phone, email, "Active");
        vendorList.add(newVendor);
        BinaryFileUtil.saveList(VENDOR_FILE, vendorList);


        loadVendorTable();
        clearFields();
        messageLabel.setText("Vendor added successfully");
    }

    @FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        clearFields();
        messageLabel.setText("");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/sabbir_2520923_FXML/ownerCondominiumManager/ManagerDashboardView.fxml",
                "Condominium Manager Dashboard");
    }

    private void loadVendorTable() {
        ArrayList<Vendor> vendorList = BinaryFileUtil.readList(VENDOR_FILE);
        vendorTable.getItems().clear();
        vendorTable.getItems().addAll(vendorList);
    }

    private void clearFields() {
        companyNameTF.clear();
        contactPersonTF.clear();
        phoneTF.clear();
        emailTF.clear();
    }
}
