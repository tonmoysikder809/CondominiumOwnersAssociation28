package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;

public class FacilityManagerDashboardViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void assignParkingButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G6_AssignParkingView.fxml", "Assign Parking");
    }

    @javafx.fxml.FXML
    public void amenityInspectionButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G4_AmenityInspectionView.fxml", "Amenity Inspection");
    }

    @javafx.fxml.FXML
    public void communityEventsButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G8_CommunityEventsView.fxml", "Community Events");
    }

    @javafx.fxml.FXML
    public void moveReqButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G7_MoveRequestsView.fxml", "Move Requests");
    }

    @javafx.fxml.FXML
    public void parkingSpaceRegistrationButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G5_ParkingSpaceRegistrationView.fxml", "Parking Space Registration");
    }

    @javafx.fxml.FXML
    public void bookingReqButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G2_BookingRequestsView.fxml", "Booking Requests");
    }

    @javafx.fxml.FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) {
        SessionManager.clearSession();
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/LoginView/LoginView.fxml", "Login");
    }

    @javafx.fxml.FXML
    public void closeAmenityButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G3_CloseAmenityView.fxml", "Close Amenity");
    }

    @javafx.fxml.FXML
    public void amenityRegistrationButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/U3G1_AmenityRegistrationView.fxml", "Amenity Registration");
    }

    @javafx.fxml.FXML
    public void changePassButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/LoginView/ChangePasswordView.fxml", "Change Password");
    }
}
