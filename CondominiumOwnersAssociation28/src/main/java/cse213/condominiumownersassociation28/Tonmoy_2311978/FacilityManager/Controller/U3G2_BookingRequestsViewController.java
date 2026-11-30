package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.AmenityBooking;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;

public class U3G2_BookingRequestsViewController
{
    @javafx.fxml.FXML
    private TableView<AmenityBooking> pendingBookingReqTableView;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> ownerTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> unitTableCol;
    @javafx.fxml.FXML
    private TextArea rejectionReasonTextArea;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> amenityTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> bookingIdTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> selectBookingIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> timeSlotTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, Integer> guestsTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, LocalDate> dateTableCol;
    @javafx.fxml.FXML
    private TableColumn<AmenityBooking, String> statusTableCol;

    @javafx.fxml.FXML
    public void initialize() {
        bookingIdTableCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        amenityTableCol.setCellValueFactory(new PropertyValueFactory<>("amenityId"));
        unitTableCol.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        ownerTableCol.setCellValueFactory(new PropertyValueFactory<>("ownerId"));
        dateTableCol.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        timeSlotTableCol.setCellValueFactory(new PropertyValueFactory<>("timeSlot"));
        guestsTableCol.setCellValueFactory(new PropertyValueFactory<>("guests"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadPendingBookings();
    }

    private void loadPendingBookings() {
        ArrayList<AmenityBooking> bookings = BinaryFileUtil.readList("BinFiles/AmenityBooking.bin");
        pendingBookingReqTableView.getItems().clear();
        selectBookingIdComboBox.getItems().clear();
        for (AmenityBooking b : bookings) {
            if (b.getStatus().equals("Pending")) {
                pendingBookingReqTableView.getItems().add(b);
                selectBookingIdComboBox.getItems().add(b.getBookingId());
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
    public void approveButtonOnAction(ActionEvent actionEvent) {
        ArrayList<AmenityBooking> list = BinaryFileUtil.readList("BinFiles/AmenityBooking.bin");
        for (AmenityBooking b : list) {
            if (b.getBookingId().equals(selectBookingIdComboBox.getValue())) {
                b.approve(SessionManager.getCurrentUser().getUserId(), LocalDate.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/AmenityBooking.bin", list);

        new Alert(Alert.AlertType.INFORMATION, "Approved").showAndWait();
        loadPendingBookings();
    }

    @javafx.fxml.FXML
    public void rejectButtonOnAction(ActionEvent actionEvent) {
        ArrayList<AmenityBooking> list = BinaryFileUtil.readList("BinFiles/AmenityBooking.bin");
        for (AmenityBooking b : list) {
            if (b.getBookingId().equals(selectBookingIdComboBox.getValue())) {
                b.reject(rejectionReasonTextArea.getText(), SessionManager.getCurrentUser().getUserId(), LocalDate.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/AmenityBooking.bin", list);

        new Alert(Alert.AlertType.INFORMATION, "Rejected").showAndWait();
        loadPendingBookings();
    }
}
