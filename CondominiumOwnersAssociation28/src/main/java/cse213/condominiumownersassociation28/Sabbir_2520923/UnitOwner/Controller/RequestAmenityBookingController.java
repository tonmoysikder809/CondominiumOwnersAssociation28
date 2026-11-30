package cse213.condominiumownersassociation28.Sabbir_2520923.UnitOwner.Controller;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Amenity;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.AmenityBooking;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Bill;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Owner;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.time.LocalDate;
import java.util.ArrayList;


public class RequestAmenityBookingController {

    @FXML
    private TableView<Amenity> amenityTable;
    @FXML
    private TableColumn<Amenity, String> nameTC;
    @FXML
    private TableColumn<Amenity, Integer> capacityTC;
    @FXML
    private TableColumn<Amenity, String> openingHoursTC;
    @FXML
    private TableColumn<Amenity, String> availableSlotsTC;
    @FXML
    private DatePicker bookingDateDP;
    @FXML
    private ComboBox<String> timeSlotCB;
    @FXML
    private TextField guestsTF;
    @FXML
    private Label messageLabel;

    private final String BOOKING_FILE = "BinFiles/AmenityBooking.bin";


    @FXML
    public void initialize() {
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        capacityTC.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        openingHoursTC.setCellValueFactory(new PropertyValueFactory<>("openingHours"));
        availableSlotsTC.setCellValueFactory(new PropertyValueFactory<>("availableSlots"));

        ArrayList<Amenity> amenityList = BinaryFileUtil.readList("BinFiles/Amenity.bin");
        for (Amenity amenity : amenityList) {
            if (amenity.getStatus().equals("Open")) {
                amenityTable.getItems().add(amenity);
            }
        }
    }


    @FXML
    public void amenityTableOnMouseClicked(MouseEvent mouseEvent) {
        Amenity selected = amenityTable.getSelectionModel().getSelectedItem();
        timeSlotCB.getItems().clear();
        if (selected == null) {
            return;
        }

        String[] slots = selected.getAvailableSlots().split(",");
        for (String slot : slots) {
            timeSlotCB.getItems().add(slot.trim());
        }
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
        Amenity selected = amenityTable.getSelectionModel().getSelectedItem();
        LocalDate bookingDate = bookingDateDP.getValue();
        String timeSlot = timeSlotCB.getValue();
        String guestsText = guestsTF.getText().trim();


        if (selected == null) {
            messageLabel.setText("Please select an amenity.");
            return;
        }
        if (bookingDate == null || bookingDate.isBefore(LocalDate.now())) {
            messageLabel.setText("Booking Date cannot be in the past.");
            return;
        }
        if (timeSlot == null) {
            messageLabel.setText("Please select a time slot.");
            return;
        }
        int guests;
        try {
            guests = Integer.parseInt(guestsText);
        } catch (NumberFormatException e) {
            messageLabel.setText("Number of guests must be a positive whole number.");
            return;
        }
        if (guests <= 0) {
            messageLabel.setText("Number of guests must be a positive whole number.");
            return;
        }


        Amenity amenity = null;
        ArrayList<Amenity> amenityList = BinaryFileUtil.readList("BinFiles/Amenity.bin");
        for (Amenity a : amenityList) {
            if (a.getAmenityId().equals(selected.getAmenityId())) {
                amenity = a;
            }
        }
        if (amenity == null || !amenity.getStatus().equals("Open")) {
            messageLabel.setText("Booking blocked: This amenity is closed.");
            return;
        }
        if (guests > amenity.getCapacity()) {
            messageLabel.setText("Booking blocked: Guests exceed the capacity of " + amenity.getCapacity() + ".");
            return;
        }



        ArrayList<AmenityBooking> bookingList = BinaryFileUtil.readList(BOOKING_FILE);
        for (AmenityBooking booking : bookingList) {
            if (booking.getStatus().equals("Approved")
                    && booking.getAmenityId().equals(amenity.getAmenityId())
                    && booking.getBookingDate().equals(bookingDate)
                    && booking.getTimeSlot().equals(timeSlot)) {
                messageLabel.setText("Booking blocked: This time slot is already booked.");
                return;
            }
        }

        Owner owner = getLoggedInOwner();
        if (owner == null || !owner.getStatus().equals("Active")) {
            messageLabel.setText("Booking blocked: Owner account is inactive.");
            return;
        }

        ArrayList<Bill> billList = BinaryFileUtil.readList("BinFiles/Bill.bin");
        for (Bill bill : billList) {
            if (bill.getUnitId().equals(owner.getUnitId())
                    && bill.getStatus().equals("Unpaid")
                    && bill.getDueDate().isBefore(LocalDate.now())) {
                messageLabel.setText("Booking blocked: You have overdue unpaid bills.");
                return;
            }
        }


        String bookingId = String.format("BKG-%03d", bookingList.size() + 1);
        AmenityBooking newBooking = new AmenityBooking(bookingId, amenity.getAmenityId(), amenity.getName(),
                owner.getOwnerId(), owner.getUnitNumber(), bookingDate, timeSlot, guests, "Pending");
        bookingList.add(newBooking);
        BinaryFileUtil.saveList(BOOKING_FILE, bookingList);


        bookingDateDP.setValue(null);
        timeSlotCB.setValue(null);
        guestsTF.clear();
        messageLabel.setText("Booking requested successfully (ID: " + bookingId + ")");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/UnitOwnerDashboardView.fxml",
                "Unit Owner Dashboard");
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
