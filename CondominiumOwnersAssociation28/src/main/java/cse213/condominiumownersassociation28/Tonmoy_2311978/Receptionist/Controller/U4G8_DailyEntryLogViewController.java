package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.EntryLog;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;

public class U4G8_DailyEntryLogViewController
{
    @javafx.fxml.FXML
    private TableView<EntryLog> dailyEntryRecordsTableView;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> nameTableCol;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, LocalDateTime> checkInTimeTableCol;
    @javafx.fxml.FXML
    private Label stillInsideCountLabel;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, LocalDateTime> checkOutTimeTableCol;
    @javafx.fxml.FXML
    private Label totalEntriesCountLabel;
    @javafx.fxml.FXML
    private DatePicker logDateDatePicker;
    @javafx.fxml.FXML
    private Label walkInCountLabel;
    @javafx.fxml.FXML
    private Label vendorWorkersCountLabel;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> entryTypeTableCol;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> unitWorkOrderTableCol;
    @javafx.fxml.FXML
    private Label preApprovalCountLabel;
    @javafx.fxml.FXML
    private Label refusedCountLabel;
    @javafx.fxml.FXML
    private TableColumn<EntryLog, String> statusTableCol;

    @javafx.fxml.FXML
    public void initialize() {
        nameTableCol.setCellValueFactory(new PropertyValueFactory<>("personName"));
        entryTypeTableCol.setCellValueFactory(new PropertyValueFactory<>("entryType"));
        unitWorkOrderTableCol.setCellValueFactory(new PropertyValueFactory<>("unitIdOrWorkOrder"));
        checkInTimeTableCol.setCellValueFactory(new PropertyValueFactory<>("checkInTime"));
        checkOutTimeTableCol.setCellValueFactory(new PropertyValueFactory<>("checkOutTime"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                "Receptionist Dashboard");
    }

    @javafx.fxml.FXML
    public void saveAsTextFileButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void generateButtonOnAction(ActionEvent actionEvent) {
        ArrayList<EntryLog> allEntries = BinaryFileUtil.readList("BinFiles/EntryLog.bin");
        dailyEntryRecordsTableView.getItems().clear();
        int preApproved = 0, walkIn = 0, vendor = 0, refused = 0, inside = 0;
        for (EntryLog e : allEntries) {
            LocalDateTime time = e.getCheckInTime();
            if (time == null) {
                time = e.getRefusedTime();
            }
            if (time != null && time.toLocalDate().equals(logDateDatePicker.getValue())) {
                dailyEntryRecordsTableView.getItems().add(e);
                if (e.getEntryType().equals("Pre-Approved")) {
                    preApproved++;
                }
                if (e.getEntryType().equals("Walk-In")) {
                    walkIn++;
                }
                if (e.getEntryType().equals("Vendor Worker")) {
                    vendor++;
                }
                if (e.getStatus().equals("Refused")) {
                    refused++;
                }
                if (e.getStatus().equals("Inside")) {
                    inside++;
                }
            }
        }

        totalEntriesCountLabel.setText("" + dailyEntryRecordsTableView.getItems().size());
        preApprovalCountLabel.setText("" + preApproved);
        walkInCountLabel.setText("" + walkIn);
        vendorWorkersCountLabel.setText("" + vendor);
        refusedCountLabel.setText("" + refused);
        stillInsideCountLabel.setText("" + inside);
    }
}
