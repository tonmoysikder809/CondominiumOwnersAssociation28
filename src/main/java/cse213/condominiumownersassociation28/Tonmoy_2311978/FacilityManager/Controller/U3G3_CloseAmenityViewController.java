package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.Amenity;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.AmenityClosure;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.AmenityBooking;
import java.time.LocalDate;
import java.util.ArrayList;
import javafx.scene.control.Alert;

public class U3G3_CloseAmenityViewController
{
    @javafx.fxml.FXML
    private DatePicker endDateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> amenityComboBox;
    @javafx.fxml.FXML
    private TextArea closureReasonTextArea;
    @javafx.fxml.FXML
    private DatePicker startDateDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
        ArrayList<Amenity> amenities = BinaryFileUtil.readList("BinFiles/Amenity.bin");
        for (Amenity a : amenities) {
            if (a.getStatus().equals("Open")) {
                amenityComboBox.getItems().add(a.getAmenityId());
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
    public void closeButtonOnAction(ActionEvent actionEvent) {
        String amenityId = amenityComboBox.getValue();
        LocalDate startDate = startDateDatePicker.getValue();
        LocalDate endDate = endDateDatePicker.getValue();

        ArrayList<AmenityClosure> closures = BinaryFileUtil.readList("BinFiles/AmenityClosure.bin");
        closures.add(new AmenityClosure(amenityId, startDate, endDate, closureReasonTextArea.getText()));
        BinaryFileUtil.saveList("BinFiles/AmenityClosure.bin", closures);

        ArrayList<AmenityBooking> bookings = BinaryFileUtil.readList("BinFiles/AmenityBooking.bin");
        for (AmenityBooking b : bookings) {
            boolean active = b.getStatus().equals("Pending") || b.getStatus().equals("Approved");
            if (b.getAmenityId().equals(amenityId) && active
                    && !b.getBookingDate().isBefore(startDate) && !b.getBookingDate().isAfter(endDate)) {
                b.cancel("Amenity closed");
            }
        }
        BinaryFileUtil.saveList("BinFiles/AmenityBooking.bin", bookings);

        new Alert(Alert.AlertType.INFORMATION, "Amenity closed").showAndWait();
    }
}
