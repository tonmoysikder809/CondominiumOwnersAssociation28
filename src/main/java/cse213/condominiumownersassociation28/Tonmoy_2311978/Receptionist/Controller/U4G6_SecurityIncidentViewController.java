package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.SecurityIncident;
import java.time.LocalTime;
import java.util.ArrayList;
import javafx.scene.control.Alert;

public class U4G6_SecurityIncidentViewController
{
    @javafx.fxml.FXML
    private DatePicker dateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> unitComboBox;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private TextField timeTextField;
    @javafx.fxml.FXML
    private ComboBox<String> incidentTypeComboBox;
    @javafx.fxml.FXML
    private TextField locationTextField;
    @javafx.fxml.FXML
    private TextField incidentIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
        incidentTypeComboBox.getItems().addAll("Noise", "Damage", "Misconduct", "Unauthorized Access", "Other");
        unitComboBox.getItems().add("None");
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                "Receptionist Dashboard");
    }

    @javafx.fxml.FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
        ArrayList<SecurityIncident> incidents = BinaryFileUtil.readList("BinFiles/SecurityIncident.bin");
        incidents.add(new SecurityIncident(incidentIdTextField.getText(), dateDatePicker.getValue(),
                LocalTime.parse(timeTextField.getText()), locationTextField.getText(), incidentTypeComboBox.getValue(),
                unitComboBox.getValue(), descriptionTextArea.getText(), SessionManager.getCurrentUser().getUserId(),
                null, null, null, "Open"));
        BinaryFileUtil.saveList("BinFiles/SecurityIncident.bin", incidents);

        new Alert(Alert.AlertType.INFORMATION, "Security incident recorded").showAndWait();
    }
}
