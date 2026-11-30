package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.Amenity;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalTime;
import java.util.ArrayList;

public class U3G1_AmenityRegistrationViewController
{
    @javafx.fxml.FXML
    private TextField amenityNameTextField;
    @javafx.fxml.FXML
    private TextField capacityTextField;
    @javafx.fxml.FXML
    private TableColumn<Amenity, String> nameTableCol;
    @javafx.fxml.FXML
    private TableColumn<Amenity, LocalTime> closingTimeTableCol;
    @javafx.fxml.FXML
    private ComboBox<LocalTime> closingTimeComboBox;
    @javafx.fxml.FXML
    private TableColumn<Amenity, LocalTime> openingTimeTableCol;
    @javafx.fxml.FXML
    private CheckBox morningAmenityTimeSlotCheckBox;
    @javafx.fxml.FXML
    private CheckBox eveningAmenityTimeSlotCheckBox;
    @javafx.fxml.FXML
    private TableView<Amenity> registeredAmenitiesTableView;
    @javafx.fxml.FXML
    private TableColumn<Amenity, String> amenityIdTableCol;
    @javafx.fxml.FXML
    private CheckBox afternoonAmenityTimeSlotCheckBox;
    @javafx.fxml.FXML
    private TableColumn<Amenity, ArrayList<String>> timeSlotsTableCol;
    @javafx.fxml.FXML
    private TableColumn<Amenity, Integer> capacityTableCol;
    @javafx.fxml.FXML
    private ComboBox<LocalTime> openingTimeComboBox;
    @javafx.fxml.FXML
    private TableColumn<Amenity, String> statusTableCol;
    @javafx.fxml.FXML
    private TextField amenityIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
        amenityIdTableCol.setCellValueFactory(new PropertyValueFactory<>("amenityId"));
        nameTableCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        capacityTableCol.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        openingTimeTableCol.setCellValueFactory(new PropertyValueFactory<>("openingTime"));
        closingTimeTableCol.setCellValueFactory(new PropertyValueFactory<>("closingTime"));
        timeSlotsTableCol.setCellValueFactory(new PropertyValueFactory<>("availableSlots"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadTable();
    }

    private void loadTable() {
        ArrayList<Amenity> amenities = BinaryFileUtil.readList("BinFiles/Amenity.bin");
        registeredAmenitiesTableView.getItems().setAll(amenities);
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                "Facility Manager Dashboard");
    }

    @javafx.fxml.FXML
    public void registerButtonOnAction(ActionEvent actionEvent) {
        ArrayList<String> slots = new ArrayList<>();
        if (morningAmenityTimeSlotCheckBox.isSelected()) {
            slots.add("Morning");
        }
        if (afternoonAmenityTimeSlotCheckBox.isSelected()) {
            slots.add("Afternoon");
        }
        if (eveningAmenityTimeSlotCheckBox.isSelected()) {
            slots.add("Evening");
        }

        ArrayList<Amenity> amenities = BinaryFileUtil.readList("BinFiles/Amenity.bin");
        amenities.add(new Amenity(amenityIdTextField.getText(), amenityNameTextField.getText(), "Open",
                Integer.parseInt(capacityTextField.getText()), openingTimeComboBox.getValue(),
                closingTimeComboBox.getValue(), slots));
        BinaryFileUtil.saveList("BinFiles/Amenity.bin", amenities);

        new Alert(Alert.AlertType.INFORMATION, "Amenity registered").showAndWait();
        loadTable();
    }
}
