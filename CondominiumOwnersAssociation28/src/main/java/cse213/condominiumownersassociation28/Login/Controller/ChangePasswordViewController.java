package cse213.condominiumownersassociation28.Login.Controller;

import cse213.condominiumownersassociation28.Shared.User;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;

public class ChangePasswordViewController
{
    @javafx.fxml.FXML
    private PasswordField newPassField;
    @javafx.fxml.FXML
    private PasswordField currentPassField;
    @javafx.fxml.FXML
    private PasswordField confirmNewPassField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        String role = SessionManager.getCurrentUser().getRole();
        if (role.equals("Facility Manager")) {
            SceneSwitcher.switchScene(actionEvent,
                    "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                    "Facility Manager Dashboard");
        } else if (role.equals("Receptionist")) {
            SceneSwitcher.switchScene(actionEvent,
                    "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                    "Receptionist Dashboard");
        } else if (role.equals("Condominium Manager")) {
            SceneSwitcher.switchScene(actionEvent,
                    "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/ManagerDashboardView.fxml",
                    "Condominium Manager Dashboard");
        } else if (role.equals("Unit Owner")) {
            SceneSwitcher.switchScene(actionEvent,
                    "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/UnitOwnerDashboardView.fxml",
                    "Unit Owner Dashboard");
        } else if (role.equals("Finance Officer")) {
            SceneSwitcher.switchScene(actionEvent,
                    "/cse213/condominiumownersassociation28/Nazmul_2220917_View/FinanceOfficerView/FinanceDashboard.fxml",
                    "Finance Dashboard");
        }
    }

    @javafx.fxml.FXML
    public void changePassButtonOnAction(ActionEvent actionEvent) {
        User user = SessionManager.getCurrentUser();
        if (user.changePassword(currentPassField.getText(), newPassField.getText())) {
            new Alert(Alert.AlertType.INFORMATION, "Password changed").showAndWait();
        } else {
            new Alert(Alert.AlertType.ERROR, "Current password is incorrect").showAndWait();
        }
    }
}
