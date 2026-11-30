package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.AmenityBooking;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.PostBookingInspection;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.DamageCharge;

public class U3G4_AmenityInspectionViewController
{
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> ownerTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> unitTableCol;
    @javafx.fxml.FXML
    private TableView<AmenityBooking> bookingsAwaitingInspectionTableView;
    @javafx.fxml.FXML
    private TextField damageAmountTextField;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> amenityTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> bookingIdComboBox;
    @javafx.fxml.FXML
    private TextArea inspectionNotesTextArea;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, LocalDate> bookingDateTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> statusTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> bookingIdTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> amenityConditionComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        bookingIdTableCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        amenityTableCol.setCellValueFactory(new PropertyValueFactory<>("amenityId"));
        unitTableCol.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        ownerTableCol.setCellValueFactory(new PropertyValueFactory<>("ownerId"));
        bookingDateTableCol.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        amenityConditionComboBox.getItems().addAll("Good", "Damaged");

        loadBookings();
    }

    private void loadBookings() {
        ArrayList<AmenityBooking> bookings = BinaryFileUtil.readList("BinFiles/AmenityBooking.bin");
        bookingsAwaitingInspectionTableView.getItems().clear();
        bookingIdComboBox.getItems().clear();
        for (AmenityBooking b : bookings) {
            if (b.getStatus().equals("Approved") && !b.getBookingDate().isAfter(LocalDate.now())) {
                bookingsAwaitingInspectionTableView.getItems().add(b);
                bookingIdComboBox.getItems().add(b.getBookingId());
            }
        }
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                "Facility Manager Dashboard");
    }

    @javafx.fxml.FXML
    public void saveInspectionButtonOnAction(ActionEvent actionEvent) {
        String bookingId = bookingIdComboBox.getValue();
        String condition = amenityConditionComboBox.getValue();
        boolean damaged = "Damaged".equals(condition);

        ArrayList<PostBookingInspection> inspections = BinaryFileUtil.readList("BinFiles/PostBookingInspection.bin");
        inspections.add(new PostBookingInspection(bookingId, condition, inspectionNotesTextArea.getText(), LocalDate.now()));
        BinaryFileUtil.saveList("BinFiles/PostBookingInspection.bin", inspections);

        ArrayList<AmenityBooking> bookings = BinaryFileUtil.readList("BinFiles/AmenityBooking.bin");
        String unitId = null;
        for (AmenityBooking b : bookings) {
            if (b.getBookingId().equals(bookingId)) {
                b.markCompleted();
                unitId = b.getUnitId();
            }
        }
        BinaryFileUtil.saveList("BinFiles/AmenityBooking.bin", bookings);

        if (damaged) {
            ArrayList<DamageCharge> charges = BinaryFileUtil.readList("BinFiles/DamageCharge.bin");
            charges.add(new DamageCharge(unitId, Double.parseDouble(damageAmountTextField.getText()), "Pending Billing"));
            BinaryFileUtil.saveList("BinFiles/DamageCharge.bin", charges);
        }

        new Alert(Alert.AlertType.INFORMATION, "Inspection saved").showAndWait();
        loadBookings();
    }
}
