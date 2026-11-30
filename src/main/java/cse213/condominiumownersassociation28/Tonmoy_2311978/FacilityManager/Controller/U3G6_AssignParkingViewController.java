package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.ParkingSpace;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.Vehicle;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;

public class U3G6_AssignParkingViewController
{
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> vehicleTypeTableCol;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> registrationNoTableCol;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> modelTableCol;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> ownerTableCol;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> unitNoTableCol;
    @javafx.fxml.FXML
    private TableView<Vehicle> vehiclesAwaitingAssignmentTableView;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> vehicleIdTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> availableParkingSpaceComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> vehicleComboBox;
    @javafx.fxml.FXML
    private TableColumn<Vehicle, String> statusTableCol;

    @javafx.fxml.FXML
    public void initialize() {
        vehicleIdTableCol.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        registrationNoTableCol.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        ownerTableCol.setCellValueFactory(new PropertyValueFactory<>("ownerId"));
        unitNoTableCol.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        vehicleTypeTableCol.setCellValueFactory(new PropertyValueFactory<>("vehicleType"));
        modelTableCol.setCellValueFactory(new PropertyValueFactory<>("model"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadData();
    }

    private void loadData() {
        ArrayList<Vehicle> vehicles = BinaryFileUtil.readList("BinFiles/Vehicle.bin");
        vehiclesAwaitingAssignmentTableView.getItems().clear();
        vehicleComboBox.getItems().clear();
        for (Vehicle v : vehicles) {
            if (v.getStatus().equals("Pending Assignment")) {
                vehiclesAwaitingAssignmentTableView.getItems().add(v);
                vehicleComboBox.getItems().add(v.getVehicleId());
            }
        }

        ArrayList<ParkingSpace> spaces = BinaryFileUtil.readList("BinFiles/ParkingSpace.bin");
        availableParkingSpaceComboBox.getItems().clear();
        for (ParkingSpace p : spaces) {
            if (p.isAvailable()) {
                availableParkingSpaceComboBox.getItems().add(p.getSpaceNumber());
            }
        }
    }

    @javafx.fxml.FXML
    public void assignButtonOnAction(ActionEvent actionEvent) {
        String vehicleId = vehicleComboBox.getValue();
        String spaceNumber = availableParkingSpaceComboBox.getValue();

        ArrayList<ParkingSpace> spaces = BinaryFileUtil.readList("BinFiles/ParkingSpace.bin");
        for (ParkingSpace p : spaces) {
            if (p.getSpaceNumber().equals(spaceNumber)) {
                p.allocate();
            }
        }
        BinaryFileUtil.saveList("BinFiles/ParkingSpace.bin", spaces);

        ArrayList<Vehicle> vehicles = BinaryFileUtil.readList("BinFiles/Vehicle.bin");
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equals(vehicleId)) {
                v.assignParkingSpace(spaceNumber);
            }
        }
        BinaryFileUtil.saveList("BinFiles/Vehicle.bin", vehicles);

        new Alert(Alert.AlertType.INFORMATION, "Parking space assigned").showAndWait();
        loadData();
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                "Facility Manager Dashboard");
    }
}
