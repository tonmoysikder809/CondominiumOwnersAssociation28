package cse213.condominiumownersassociation28.Login.Controller;

import cse213.condominiumownersassociation28.Shared.User;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class LoginViewController
{
    @javafx.fxml.FXML
    private PasswordField passwordField;
    @javafx.fxml.FXML
    private TextField userIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loginButtonOnAction(ActionEvent actionEvent) {
        ArrayList<User> users = BinaryFileUtil.readList("BinFiles/User.bin");
        for (User user : users) {
            if (user.login(userIdTextField.getText(), passwordField.getText())) {
                SessionManager.setCurrentUser(user);

                if (user.getRole().equals("Facility Manager")) {
                    SceneSwitcher.switchScene(actionEvent,
                            "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                            "Facility Manager Dashboard");
                } else if (user.getRole().equals("Receptionist")) {
                    SceneSwitcher.switchScene(actionEvent,
                            "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                            "Receptionist Dashboard");
                } else if (user.getRole().equals("Condominium Manager")) {
                    SceneSwitcher.switchScene(actionEvent,
                            "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/ManagerDashboardView.fxml",
                            "Condominium Manager Dashboard");
                } else if (user.getRole().equals("Unit Owner")) {
                    SceneSwitcher.switchScene(actionEvent,
                            "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/UnitOwnerDashboardView.fxml",
                            "Unit Owner Dashboard");
                } else if (user.getRole().equals("Finance Officer")) {
                    SceneSwitcher.switchScene(actionEvent,
                            "/cse213/condominiumownersassociation28/Nazmul_2220917_View/FinanceOfficerView/FinanceDashboard.fxml",
                            "Finance Dashboard");
                }

                return;
            }
        }

        new Alert(Alert.AlertType.ERROR, "Invalid User ID or password").showAndWait();
    }
}
