package cse213.condominiumownersassociation28.sabbir_2520923_java.ownerCondominiumManager;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Owner;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Unit;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class RegisterOwnerController {

    @FXML
    private ComboBox<String> unitCB;
    @FXML
    private TextField nameTF;
    @FXML
    private TextField nidTF;
    @FXML
    private TextField phoneTF;
    @FXML
    private TextField emailTF;
    @FXML
    private Label messageLabel;
    @FXML
    private TableView<Owner> ownerTable;
    @FXML
    private TableColumn<Owner, String> ownerIdTC;
    @FXML
    private TableColumn<Owner, String> nameTC;
    @FXML
    private TableColumn<Owner, String> nidTC;
    @FXML
    private TableColumn<Owner, String> phoneTC;
    @FXML
    private TableColumn<Owner, String> emailTC;
    @FXML
    private TableColumn<Owner, String> unitNumberTC;
    @FXML
    private TableColumn<Owner, String> statusTC;

    private final String UNIT_FILE = "BinFiles/Unit.bin";
    private final String OWNER_FILE = "BinFiles/Owner.bin";


    @FXML
    public void initialize() {
        ownerIdTC.setCellValueFactory(new PropertyValueFactory<>("ownerId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        nidTC.setCellValueFactory(new PropertyValueFactory<>("nid"));
        phoneTC.setCellValueFactory(new PropertyValueFactory<>("phone"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));
        unitNumberTC.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadVacantUnits();
        loadOwnerTable();
    }

    @FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
        String selectedUnit = unitCB.getValue();
        String name = nameTF.getText().trim();
        String nid = nidTF.getText().trim();
        String phone = phoneTF.getText().trim();
        String email = emailTF.getText().trim();


        if (selectedUnit == null) {
            messageLabel.setText("Please select a vacant unit.");
            return;
        }
        if (!name.matches("[A-Za-z ]{3,60}")) {
            messageLabel.setText("Owner name is required.");
            return;
        }
        if (!nid.matches("\\d{10}|\\d{13}|\\d{17}")) {
            messageLabel.setText("Valid NID number is required.");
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


        String unitId = selectedUnit.split(" - ")[0];


        ArrayList<Unit> unitList = BinaryFileUtil.readList(UNIT_FILE);
        ArrayList<Owner> ownerList = BinaryFileUtil.readList(OWNER_FILE);

        Unit selectedUnitRecord = null;
        for (Unit unit : unitList) {
            if (unit.getUnitId().equals(unitId)) {
                selectedUnitRecord = unit;
            }
        }

        boolean nidAlreadyExists = false;
        for (Owner owner : ownerList) {
            if (owner.getNid().equals(nid)) {
                nidAlreadyExists = true;
            }
        }

        if (selectedUnitRecord == null || !selectedUnitRecord.getStatus().equals("Vacant") || nidAlreadyExists) {
            messageLabel.setText("Selected unit is already occupied or NID is already registered");
            return;
        }


        String ownerId = String.format("OWN-%03d", ownerList.size() + 1);
        Owner newOwner = new Owner(ownerId, unitId, selectedUnitRecord.getUnitNumber(), name, nid, phone, email, "Active");
        ownerList.add(newOwner);
        BinaryFileUtil.saveList(OWNER_FILE, ownerList);

        selectedUnitRecord.setStatus("Occupied");
        BinaryFileUtil.saveList(UNIT_FILE, unitList);


        loadVacantUnits();
        loadOwnerTable();
        clearFields();
        messageLabel.setText("Owner registered successfully");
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

    private void loadVacantUnits() {
        ArrayList<Unit> unitList = BinaryFileUtil.readList(UNIT_FILE);
        unitCB.getItems().clear();
        for (Unit unit : unitList) {
            if (unit.getStatus().equals("Vacant")) {
                unitCB.getItems().add(unit.getUnitId() + " - " + unit.getUnitNumber());
            }
        }
    }

    private void loadOwnerTable() {
        ArrayList<Owner> ownerList = BinaryFileUtil.readList(OWNER_FILE);
        ownerTable.getItems().clear();
        ownerTable.getItems().addAll(ownerList);
    }

    private void clearFields() {
        unitCB.setValue(null);
        nameTF.clear();
        nidTF.clear();
        phoneTF.clear();
        emailTF.clear();
    }
}
