package cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.MoveRequest;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;

public class U3G7_MoveRequestsViewController
{
    @javafx.fxml.FXML
    private TableColumn<MoveRequest, String> reqIdTableCol;
    @javafx.fxml.FXML
    private TableColumn<MoveRequest, String> ownerTableCol;
    @javafx.fxml.FXML
    private TableColumn<MoveRequest, String> unitTableCol;
    @javafx.fxml.FXML
    private TableView<MoveRequest> pendingMoveReqTableView;
    @javafx.fxml.FXML
    private TableColumn<MoveRequest, String> moveTypeTableCol;
    @javafx.fxml.FXML
    private TextArea rejectionReasonTextArea;
    @javafx.fxml.FXML
    private TableColumn<MoveRequest, LocalDate> preferredDateTableCol;
    @javafx.fxml.FXML
    private TableColumn<MoveRequest, String> timeSlotTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> reqIdComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        reqIdTableCol.setCellValueFactory(new PropertyValueFactory<>("moveRequestId"));
        moveTypeTableCol.setCellValueFactory(new PropertyValueFactory<>("moveType"));
        preferredDateTableCol.setCellValueFactory(new PropertyValueFactory<>("preferredDate"));
        timeSlotTableCol.setCellValueFactory(new PropertyValueFactory<>("timeSlot"));
        unitTableCol.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        ownerTableCol.setCellValueFactory(new PropertyValueFactory<>("ownerId"));

        loadPendingRequests();
    }

    private void loadPendingRequests() {
        ArrayList<MoveRequest> requests = BinaryFileUtil.readList("BinFiles/MoveRequest.bin");
        pendingMoveReqTableView.getItems().clear();
        reqIdComboBox.getItems().clear();
        for (MoveRequest m : requests) {
            if (m.getStatus().equals("Pending")) {
                pendingMoveReqTableView.getItems().add(m);
                reqIdComboBox.getItems().add(m.getMoveRequestId());
            }
        }
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/FacilityManagerView/FacilityManagerDashboardView.fxml",
                "Facility Manager Dashboard");
    }

    @javafx.fxml.FXML
    public void approveButtonOnAction(ActionEvent actionEvent) {
        ArrayList<MoveRequest> list = BinaryFileUtil.readList("BinFiles/MoveRequest.bin");
        for (MoveRequest m : list) {
            if (m.getMoveRequestId().equals(reqIdComboBox.getValue())) {
                m.approve(SessionManager.getCurrentUser().getUserId(), LocalDate.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/MoveRequest.bin", list);

        new Alert(Alert.AlertType.INFORMATION, "Approved").showAndWait();
        loadPendingRequests();
    }

    @javafx.fxml.FXML
    public void rejectButtonOnAction(ActionEvent actionEvent) {
        ArrayList<MoveRequest> list = BinaryFileUtil.readList("BinFiles/MoveRequest.bin");
        for (MoveRequest m : list) {
            if (m.getMoveRequestId().equals(reqIdComboBox.getValue())) {
                m.reject(rejectionReasonTextArea.getText(), SessionManager.getCurrentUser().getUserId(), LocalDate.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/MoveRequest.bin", list);

        new Alert(Alert.AlertType.INFORMATION, "Rejected").showAndWait();
        loadPendingRequests();
    }
}
