package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.EntryLog;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;

public class U4G4_CheckOutViewController
{
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> entryTypeTableCol;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> nameTableCol;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, LocalDateTime> checkInTimeTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> entryIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> unitWorkOrderTableCol;
    @javafx.fxml.FXML
    private TableView<EntryLog> activeEntriesTableView;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> entryIdTableCol;

    @javafx.fxml.FXML
    public void initialize() {
        entryIdTableCol.setCellValueFactory(new PropertyValueFactory<>("entryId"));
        nameTableCol.setCellValueFactory(new PropertyValueFactory<>("personName"));
        entryTypeTableCol.setCellValueFactory(new PropertyValueFactory<>("entryType"));
        unitWorkOrderTableCol.setCellValueFactory(new PropertyValueFactory<>("unitIdOrWorkOrder"));
        checkInTimeTableCol.setCellValueFactory(new PropertyValueFactory<>("checkInTime"));

        loadActiveEntries();
    }

    private void loadActiveEntries() {
        ArrayList<EntryLog> entries = BinaryFileUtil.readList("BinFiles/EntryLog.bin");
        activeEntriesTableView.getItems().clear();
        entryIdComboBox.getItems().clear();
        for (EntryLog e : entries) {
            if (e.isStillInside()) {
                activeEntriesTableView.getItems().add(e);
                entryIdComboBox.getItems().add(e.getEntryId());
            }
        }
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                "Receptionist Dashboard");
    }

    @javafx.fxml.FXML
    public void checkOutButtonOnAction(ActionEvent actionEvent) {
        ArrayList<EntryLog> entries = BinaryFileUtil.readList("BinFiles/EntryLog.bin");
        for (EntryLog e : entries) {
            if (e.getEntryId().equals(entryIdComboBox.getValue())) {
                e.recordExit(LocalDateTime.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/EntryLog.bin", entries);

        new Alert(Alert.AlertType.INFORMATION, "Check-out recorded").showAndWait();
        loadActiveEntries();
    }
}
