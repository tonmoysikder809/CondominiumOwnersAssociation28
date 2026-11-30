package cse213.condominiumownersassociation28.Sabbir_2520923.UnitOwner.Controller;

import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;


public class UnitOwnerDashboardController {

    private final String LOGIN_FXML = "/cse213/condominiumownersassociation28/LoginView/LoginView.fxml";
    private final String CHANGE_PASSWORD_FXML = "/cse213/condominiumownersassociation28/LoginView/ChangePasswordView.fxml";

    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        welcomeLabel.setText("Welcome, " + SessionManager.getCurrentUser().getUsername());
    }

    @FXML
    public void maintenanceRequestButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/SubmitMaintenanceRequestView.fxml", "Submit Maintenance Request");
    }

    @FXML
    public void preApproveVisitorButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/PreApproveVisitorView.fxml", "Pre-Approve Visitor");
    }

    @FXML
    public void paymentHistoryButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/DownloadMoneyReceiptView.fxml", "Download Money Receipt");
    }

    @FXML
    public void amenityBookingButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/RequestAmenityBookingView.fxml", "Request Amenity Booking");
    }

    @FXML
    public void billingPaymentsButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/SubmitPaymentDetailsView.fxml", "Submit Payment Details");
    }

    @FXML
    public void ownershipTransferButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/ApplyOwnershipTransferView.fxml", "Apply for Ownership Transfer");
    }

    @FXML
    public void vehicleRegistrationButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/RegisterVehicleView.fxml", "Register Vehicle");
    }

    @FXML
    public void moveRequestButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/RequestMoveDateView.fxml", "Request Move Date");
    }

    @FXML
    public void changePasswordButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, CHANGE_PASSWORD_FXML, "Change Password");
    }

    @FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) {
        SessionManager.getCurrentUser().logout();
        SceneSwitcher.switchScene(actionEvent, LOGIN_FXML, "Login");
    }
}
