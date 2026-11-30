package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class U4G3_VendorWorkerCheckInViewController
{
    @javafx.fxml.FXML
    private ComboBox workOrderComboBox;
    @javafx.fxml.FXML
    private TableView authorizedWorkersTableView;
    @javafx.fxml.FXML
    private TableColumn workerNameTableCol;
    @javafx.fxml.FXML
    private TableColumn idNumberTableCol;
    @javafx.fxml.FXML
    private TableColumn entryStatusTableCol;
    @javafx.fxml.FXML
    private TextField idNumberTextField;
    @javafx.fxml.FXML
    private TextField entryIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                "Receptionist Dashboard");
    }

    @javafx.fxml.FXML
    public void checkInWorkerButtonOnAction(ActionEvent actionEvent) {
    }
}
