package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;

public class ReceptionistDashboardViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void resolveIncidentButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G7_ResolveIncidentView.fxml", "Resolve Incident");
    }

    @javafx.fxml.FXML
    public void visitorCheckInButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G2_VisitorCheckInView.fxml", "Visitor Check-In");
    }

    @javafx.fxml.FXML
    public void commonAreaProblemButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G5_CommonAreaProblemView.fxml", "Common Area Problem");
    }

    @javafx.fxml.FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) {
        SessionManager.clearSession();
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/LoginView/LoginView.fxml", "Login");
    }

    @javafx.fxml.FXML
    public void securityIncidentButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G6_SecurityIncidentView.fxml", "Security Incident");
    }

    @javafx.fxml.FXML
    public void parcelManagementButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G1_ParcelManagementView.fxml", "Parcel Management");
    }

    @javafx.fxml.FXML
    public void vendorWorkerCheckInButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G3_VendorWorkerCheckInView.fxml", "Vendor Worker Check-In");
    }

    @javafx.fxml.FXML
    public void changePassButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/LoginView/ChangePasswordView.fxml", "Change Password");
    }

    @javafx.fxml.FXML
    public void dailyEntryLogButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G8_DailyEntryLogView.fxml", "Daily Entry Log");
    }

    @javafx.fxml.FXML
    public void checkOutButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/U4G4_CheckOutView.fxml", "Check Out");
    }
}
