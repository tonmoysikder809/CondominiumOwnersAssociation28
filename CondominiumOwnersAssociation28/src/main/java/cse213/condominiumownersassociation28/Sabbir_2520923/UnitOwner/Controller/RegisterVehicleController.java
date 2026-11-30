package cse213.condominiumownersassociation28.Sabbir_2520923.UnitOwner.Controller;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Owner;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Vehicle;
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


public class RegisterVehicleController {

    @FXML
    private TextField registrationNumberTF;
    @FXML
    private TextField makeTF;
    @FXML
    private TextField modelTF;
    @FXML
    private ComboBox<String> vehicleTypeCB;
    @FXML
    private Label messageLabel;
    @FXML
    private TableView<Vehicle> vehicleTable;
    @FXML
    private TableColumn<Vehicle, String> registrationNumberTC;
    @FXML
    private TableColumn<Vehicle, String> makeTC;
    @FXML
    private TableColumn<Vehicle, String> modelTC;
    @FXML
    private TableColumn<Vehicle, String> vehicleTypeTC;

    private final String VEHICLE_FILE = "BinFiles/Vehicle.bin";

    @FXML
    public void initialize() {
        registrationNumberTC.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        makeTC.setCellValueFactory(new PropertyValueFactory<>("make"));
        modelTC.setCellValueFactory(new PropertyValueFactory<>("model"));
        vehicleTypeTC.setCellValueFactory(new PropertyValueFactory<>("vehicleType"));

        vehicleTypeCB.getItems().addAll("Car", "Motorcycle", "SUV", "Other");
        loadMyVehicles();
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
        String registrationNumber = registrationNumberTF.getText().trim();
        String make = makeTF.getText().trim();
        String model = modelTF.getText().trim();
        String vehicleType = vehicleTypeCB.getValue();


        if (!registrationNumber.matches("[A-Za-z0-9-]{4,20}")) {
            messageLabel.setText("Registration Number is required.");
            return;
        }
        if (make.length() < 2 || make.length() > 30) {
            messageLabel.setText("Vehicle Make is required.");
            return;
        }
        if (model.length() < 1 || model.length() > 30) {
            messageLabel.setText("Vehicle Model is required.");
            return;
        }
        if (vehicleType == null) {
            messageLabel.setText("Please select a vehicle type.");
            return;
        }


        Owner owner = getLoggedInOwner();
        if (owner == null || !owner.getStatus().equals("Active")) {
            messageLabel.setText("Registration blocked: Owner account is inactive");
            return;
        }


        String normalizedNumber = registrationNumber.toUpperCase().replace(" ", "");

        ArrayList<Vehicle> vehicleList = BinaryFileUtil.readList(VEHICLE_FILE);
        for (Vehicle vehicle : vehicleList) {
            if (vehicle.getRegistrationNumber().toUpperCase().replace(" ", "").equals(normalizedNumber)) {
                messageLabel.setText("Vehicle with this Registration Number is already registered");
                return;
            }
        }


        String vehicleId = String.format("VEH-%03d", vehicleList.size() + 1);
        Vehicle newVehicle = new Vehicle(vehicleId, owner.getOwnerId(), owner.getUnitNumber(),
                normalizedNumber, make, model, vehicleType, "Pending Assignment");
        vehicleList.add(newVehicle);
        BinaryFileUtil.saveList(VEHICLE_FILE, vehicleList);


        loadMyVehicles();
        clearFields();
        messageLabel.setText("Vehicle registered successfully");
    }

    @FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        clearFields();
        messageLabel.setText("");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/UnitOwnerDashboardView.fxml",
                "Unit Owner Dashboard");
    }

    private void loadMyVehicles() {
        Owner owner = getLoggedInOwner();
        vehicleTable.getItems().clear();
        if (owner == null) {
            return;
        }
        ArrayList<Vehicle> vehicleList = BinaryFileUtil.readList(VEHICLE_FILE);
        for (Vehicle vehicle : vehicleList) {
            if (vehicle.getUnitNumber().equals(owner.getUnitNumber())) {
                vehicleTable.getItems().add(vehicle);
            }
        }
    }

    private void clearFields() {
        registrationNumberTF.clear();
        makeTF.clear();
        modelTF.clear();
        vehicleTypeCB.setValue(null);
    }


    private Owner getLoggedInOwner() {
        UnitOwner unitOwner = (UnitOwner) SessionManager.getCurrentUser();
        ArrayList<Owner> ownerList = BinaryFileUtil.readList("BinFiles/Owner.bin");
        for (Owner owner : ownerList) {
            if (owner.getOwnerId().equals(unitOwner.getOwnerId())) {
                return owner;
            }
        }
        return null;
    }
}
