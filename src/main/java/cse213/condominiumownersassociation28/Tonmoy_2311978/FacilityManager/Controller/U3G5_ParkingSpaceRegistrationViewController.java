package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.ParkingSpace;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import javafx.scene.control.Alert;

public class U3G5_ParkingSpaceRegistrationViewController
{
    @javafx.fxml.FXML
    private TableView<ParkingSpace> registeredParkingSpacesTableView;
    @javafx.fxml.FXML
    private TableColumn<ParkingSpace, String> availabilityTableCol;
    @javafx.fxml.FXML
    private TextField spaceNumberTextField;
    @javafx.fxml.FXML
    private TableColumn<ParkingSpace, String> spaceNumberTableCol;
    @javafx.fxml.FXML
    private TableColumn<ParkingSpace, String> locationTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> locationComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        spaceNumberTableCol.setCellValueFactory(new PropertyValueFactory<>("spaceNumber"));
        locationTableCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        availabilityTableCol.setCellValueFactory(new PropertyValueFactory<>("availabilityStatus"));

        locationComboBox.getItems().addAll("Basement-1", "Basement-2", "Ground Floor");
        loadTable();
    }

    private void loadTable() {
        ArrayList<ParkingSpace> spaces = BinaryFileUtil.readList("BinFiles/ParkingSpace.bin");
        registeredParkingSpacesTableView.getItems().setAll(spaces);
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                "Facility Manager Dashboard");
    }

    @javafx.fxml.FXML
    public void registerParkingSpaceButtonOnAction(ActionEvent actionEvent) {
        ArrayList<ParkingSpace> spaces = BinaryFileUtil.readList("BinFiles/ParkingSpace.bin");
        spaces.add(new ParkingSpace(spaceNumberTextField.getText(), locationComboBox.getValue(), "Available"));
        BinaryFileUtil.saveList("BinFiles/ParkingSpace.bin", spaces);

        new Alert(Alert.AlertType.INFORMATION, "Parking space registered").showAndWait();
        loadTable();
    }
}
