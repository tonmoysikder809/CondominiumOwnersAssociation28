package cse213.condominiumownersassociation28.Sabbir_2520923.OwnerCondominiumManager.Controller;

import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;


public class ManagerDashboardController {


    private final String LOGIN_FXML = "/cse213/condominiumownersassociation28/LoginView/LoginView.fxml";
    private final String CHANGE_PASSWORD_FXML = "/cse213/condominiumownersassociation28/LoginView/ChangePasswordView.fxml";

    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        welcomeLabel.setText("Welcome, " + SessionManager.getCurrentUser().getUsername());
    }

    @FXML
    public void registerUnitButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/RegisterUnitView.fxml", "Register Unit");
    }

    @FXML
    public void registerOwnerButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/RegisterOwnerView.fxml", "Register Owner");
    }

    @FXML
    public void updateOwnerContactButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/UpdateOwnerContactView.fxml", "Update Owner Contact");
    }

    @FXML
    public void maintenanceRequestsButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/ReviewMaintenanceRequestsView.fxml", "Review Maintenance Requests");
    }

    @FXML
    public void ownershipTransfersButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/ProcessOwnershipTransferView.fxml", "Process Ownership Transfer");
    }

    @FXML
    public void operationsReportButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/PrepareOperationsReportView.fxml", "Monthly Operations Report");
    }

    @FXML
    public void vendorListButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/AddVendorView.fxml", "Add Vendor");
    }

    @FXML
    public void userAccountsButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/CreateUserAccountView.fxml", "Create User Accounts");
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
