package cse213.condominiumownersassociation28.sabbir_2520923_java.ownerCondominiumManager;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.MaintenanceRequest;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.time.LocalDate;
import java.util.ArrayList;


public class ReviewMaintenanceRequestsController {

    @FXML
    private TableView<MaintenanceRequest> requestTable;
    @FXML
    private TableColumn<MaintenanceRequest, String> requestIdTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> unitNumberTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> areaTypeTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> categoryTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> urgencyTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> sourceTC;
    @FXML
    private Label requestIdLabel;
    @FXML
    private Label unitAreaLabel;
    @FXML
    private Label requestDateLabel;
    @FXML
    private TextArea descriptionTA;
    @FXML
    private ComboBox<String> decisionCB;
    @FXML
    private TextArea reasonTA;
    @FXML
    private Label messageLabel;

    private final String REQUEST_FILE = "BinFiles/MaintenanceRequest.bin";


    @FXML
    public void initialize() {
        requestIdTC.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        unitNumberTC.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        areaTypeTC.setCellValueFactory(new PropertyValueFactory<>("areaType"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        urgencyTC.setCellValueFactory(new PropertyValueFactory<>("urgency"));
        sourceTC.setCellValueFactory(new PropertyValueFactory<>("source"));

        decisionCB.getItems().addAll("Accept", "Reject");
        descriptionTA.setEditable(false);
        requestTable.setPlaceholder(new Label("No pending maintenance requests found"));

        loadPendingRequests();
    }


    @FXML
    public void requestTableOnMouseClicked(MouseEvent mouseEvent) {
        MaintenanceRequest selected = requestTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        requestIdLabel.setText(selected.getRequestId());
        unitAreaLabel.setText(selected.getUnitNumber() + " (" + selected.getAreaType() + ")");
        requestDateLabel.setText(String.valueOf(selected.getRequestDate()));
        descriptionTA.setText(selected.getDescription());
    }

    @FXML
    public void submitDecisionButtonOnAction(ActionEvent actionEvent) {
        MaintenanceRequest selected = requestTable.getSelectionModel().getSelectedItem();
        String decision = decisionCB.getValue();
        String reason = reasonTA.getText().trim();


        if (selected == null) {
            messageLabel.setText("Please select a maintenance request.");
            return;
        }
        if (decision == null) {
            messageLabel.setText("Please select Accept or Reject.");
            return;
        }
        if (decision.equals("Reject") && (reason.length() < 5 || reason.length() > 200)) {
            messageLabel.setText("Rejection reason is required (5 to 200 characters).");
            return;
        }


        ArrayList<MaintenanceRequest> requestList = BinaryFileUtil.readList(REQUEST_FILE);
        MaintenanceRequest requestToUpdate = null;
        for (MaintenanceRequest request : requestList) {
            if (request.getRequestId().equals(selected.getRequestId())) {
                requestToUpdate = request;
            }
        }
        if (requestToUpdate == null || !requestToUpdate.getStatus().equals("Pending")) {
            messageLabel.setText("Action blocked: Request has already been reviewed");
            loadPendingRequests();
            return;
        }


        String newStatus;
        if (decision.equals("Accept")) {
            newStatus = "Accepted";
        } else {
            newStatus = "Rejected";
        }
        requestToUpdate.setStatus(newStatus);
        requestToUpdate.setReason(reason);
        requestToUpdate.setDecisionDate(LocalDate.now());
        requestToUpdate.setDecidedBy(SessionManager.getCurrentUser().getUserId());
        BinaryFileUtil.saveList(REQUEST_FILE, requestList);


        loadPendingRequests();
        clearDetails();
        messageLabel.setText("Maintenance request " + requestToUpdate.getRequestId() + " marked as " + newStatus);
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/sabbir_2520923_FXML/ownerCondominiumManager/ManagerDashboardView.fxml",
                "Condominium Manager Dashboard");
    }

    private void loadPendingRequests() {
        ArrayList<MaintenanceRequest> requestList = BinaryFileUtil.readList(REQUEST_FILE);
        requestTable.getItems().clear();
        for (MaintenanceRequest request : requestList) {
            if (request.getStatus().equals("Pending")) {
                requestTable.getItems().add(request);
            }
        }
    }

    private void clearDetails() {
        requestIdLabel.setText("-");
        unitAreaLabel.setText("-");
        requestDateLabel.setText("-");
        descriptionTA.clear();
        decisionCB.setValue(null);
        reasonTA.clear();
    }
}
