package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.Amenity;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.CommunityEvent;
import java.util.ArrayList;
import javafx.scene.control.Alert;

public class U3G8_CommunityEventsViewController
{
    @javafx.fxml.FXML
    private DatePicker eventDateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> amenityComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> timeSlotComboBox;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private TextField eventTitleTextField;

    @javafx.fxml.FXML
    public void initialize() {
        ArrayList<Amenity> amenities = BinaryFileUtil.readList("BinFiles/Amenity.bin");
        for (Amenity a : amenities) {
            if (a.getStatus().equals("Open")) {
                amenityComboBox.getItems().add(a.getAmenityId());
            }
        }

        timeSlotComboBox.getItems().addAll("Morning", "Afternoon", "Evening");
    }

    @javafx.fxml.FXML
    public void createCommunityButtonOnAction(ActionEvent actionEvent) {
        ArrayList<CommunityEvent> events = BinaryFileUtil.readList("BinFiles/CommunityEvent.bin");
        events.add(new CommunityEvent(amenityComboBox.getValue(), eventTitleTextField.getText(), eventDateDatePicker.getValue(),
                timeSlotComboBox.getValue(), descriptionTextArea.getText(), "Scheduled"));
        BinaryFileUtil.saveList("BinFiles/CommunityEvent.bin", events);

        new Alert(Alert.AlertType.INFORMATION, "Event created").showAndWait();
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                "Facility Manager Dashboard");
    }
}
