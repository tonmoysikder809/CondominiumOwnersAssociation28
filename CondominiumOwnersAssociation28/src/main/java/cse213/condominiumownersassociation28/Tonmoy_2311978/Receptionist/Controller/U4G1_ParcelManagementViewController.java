package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.Parcel;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import javafx.scene.control.Alert;

public class U4G1_ParcelManagementViewController
{
    @javafx.fxml.FXML
    private TextField courierTextField;
    @javafx.fxml.FXML
    private TableColumn<Parcel, String> courierTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> unitComboBox;
    @javafx.fxml.FXML
    private TableView<Parcel> parcelRecordsTableView;
    @javafx.fxml.FXML
    private TableColumn<Parcel, String> unitTableCol;
    @javafx.fxml.FXML
    private TableColumn<Parcel, String> descriptionTableCol;
    @javafx.fxml.FXML
    private TableColumn<Parcel, LocalDateTime> receivedTimeTableCol;
    @javafx.fxml.FXML
    private TableColumn<Parcel, String> parcelIdTableCol;
    @javafx.fxml.FXML
    private TextField descriptionTextField;
    @javafx.fxml.FXML
    private TextField collectorNameTextField;
    @javafx.fxml.FXML
    private TableColumn<Parcel, String> statusTableCol;
    @javafx.fxml.FXML
    private TextField parcelIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
        parcelIdTableCol.setCellValueFactory(new PropertyValueFactory<>("parcelId"));
        unitTableCol.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        courierTableCol.setCellValueFactory(new PropertyValueFactory<>("courier"));
        descriptionTableCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        receivedTimeTableCol.setCellValueFactory(new PropertyValueFactory<>("receivedTimestamp"));

        loadTable();
    }

    private void loadTable() {
        ArrayList<Parcel> parcels = BinaryFileUtil.readList("BinFiles/Parcel.bin");
        parcelRecordsTableView.getItems().setAll(parcels);
    }

    @javafx.fxml.FXML
    public void recordParcelButtonOnAction(ActionEvent actionEvent) {
        ArrayList<Parcel> parcels = BinaryFileUtil.readList("BinFiles/Parcel.bin");
        parcels.add(new Parcel(parcelIdTextField.getText(), unitComboBox.getValue(), courierTextField.getText(),
                descriptionTextField.getText(), LocalDateTime.now(), null, null, "Received"));
        BinaryFileUtil.saveList("BinFiles/Parcel.bin", parcels);

        new Alert(Alert.AlertType.INFORMATION, "Parcel recorded").showAndWait();
        loadTable();
    }

    @javafx.fxml.FXML
    public void recordCollectionButtonOnAction(ActionEvent actionEvent) {
        Parcel selected = parcelRecordsTableView.getSelectionModel().getSelectedItem();

        ArrayList<Parcel> parcels = BinaryFileUtil.readList("BinFiles/Parcel.bin");
        for (Parcel p : parcels) {
            if (p.getParcelId().equals(selected.getParcelId())) {
                p.markCollected(collectorNameTextField.getText(), LocalDateTime.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/Parcel.bin", parcels);

        new Alert(Alert.AlertType.INFORMATION, "Parcel collected").showAndWait();
        loadTable();
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                "Receptionist Dashboard");
    }
}
