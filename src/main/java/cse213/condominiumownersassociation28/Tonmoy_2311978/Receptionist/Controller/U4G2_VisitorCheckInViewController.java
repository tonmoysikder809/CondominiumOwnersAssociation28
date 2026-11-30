package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.EntryLog;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javafx.scene.control.Alert;

public class U4G2_VisitorCheckInViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> unitComboBox;
    @javafx.fxml.FXML
    private TextField visitorsContactNoTextField;
    @javafx.fxml.FXML
    private TextField visitorNameTextField;
    @javafx.fxml.FXML
    private TextField purposeTextField;
    @javafx.fxml.FXML
    private ComboBox<String> ownerConfirmationComboBox;
    @javafx.fxml.FXML
    private TextField entryIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
        ownerConfirmationComboBox.getItems().addAll("Owner Confirmed", "Owner Refused");
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                "Receptionist Dashboard");
    }

    @javafx.fxml.FXML
    public void checkInButtonOnAction(ActionEvent actionEvent) {
        ArrayList<EntryLog> entries = BinaryFileUtil.readList("BinFiles/EntryLog.bin");

        if ("Owner Refused".equals(ownerConfirmationComboBox.getValue())) {
            entries.add(new EntryLog(entryIdTextField.getText(), visitorNameTextField.getText(), visitorsContactNoTextField.getText(),
                    "Walk-In", unitComboBox.getValue(), null, null, purposeTextField.getText(), null, null, "Refused", LocalDateTime.now()));
        } else {
            entries.add(new EntryLog(entryIdTextField.getText(), visitorNameTextField.getText(), visitorsContactNoTextField.getText(),
                    "Walk-In", unitComboBox.getValue(), null, null, purposeTextField.getText(), LocalDateTime.now(), null, "Inside", null));
        }
        BinaryFileUtil.saveList("BinFiles/EntryLog.bin", entries);

        new Alert(Alert.AlertType.INFORMATION, "Visitor entry saved").showAndWait();
    }
}
