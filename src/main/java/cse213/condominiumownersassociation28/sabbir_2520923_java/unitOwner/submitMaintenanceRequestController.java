package cse213.condominiumownersassociation28.sabbir_2520923_java.unitOwner;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.MaintenanceRequest;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Owner;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.user.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class SubmitMaintenanceRequestController {

    @FXML
    private ComboBox<String> areaTypeCB;
    @FXML
    private ComboBox<String> categoryCB;
    @FXML
    private ComboBox<String> urgencyCB;
    @FXML
    private TextArea descriptionTA;
    @FXML
    private Label messageLabel;
    @FXML
    private TableView<MaintenanceRequest> requestTable;
    @FXML
    private TableColumn<MaintenanceRequest, String> requestIdTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> areaTypeTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> categoryTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> urgencyTC;
    @FXML
    private TableColumn<MaintenanceRequest, LocalDate> requestDateTC;
    @FXML
    private TableColumn<MaintenanceRequest, String> statusTC;

    private final String REQUEST_FILE = "BinFiles/MaintenanceRequest.bin";
    @FXML
    private TableColumn statusTC11;
    @FXML
    private TableColumn statusTC1;


    @FXML
    public void initialize() {
        requestIdTC.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        areaTypeTC.setCellValueFactory(new PropertyValueFactory<>("areaType"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        urgencyTC.setCellValueFactory(new PropertyValueFactory<>("urgency"));
        requestDateTC.setCellValueFactory(new PropertyValueFactory<>("requestDate"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        areaTypeCB.getItems().addAll("My Unit", "Common Area");
        categoryCB.getItems().addAll("Plumbing", "Electrical", "Carpentry", "Painting", "Cleaning", "Lift", "Other");
        urgencyCB.getItems().addAll("Low", "Medium", "High");

        loadMyRequests();
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
        String areaType = areaTypeCB.getValue();
        String category = categoryCB.getValue();
        String urgency = urgencyCB.getValue();
        String description = descriptionTA.getText().trim();


        if (areaType == null) {
            messageLabel.setText("Please select an area type.");
            return;
        }
        if (category == null) {
            messageLabel.setText("Please select an issue category.");
            return;
        }
        if (urgency == null) {
            messageLabel.setText("Please select an urgency level.");
            return;
        }
        if (description.length() < 10 || description.length() > 300) {
            messageLabel.setText("Description must be 10 to 300 characters.");
            return;
        }


        Owner owner = getLoggedInOwner();
        if (owner == null || !owner.getStatus().equals("Active")) {
            messageLabel.setText("Submission blocked: Owner account is inactive");
            return;
        }


        ArrayList<MaintenanceRequest> requestList = BinaryFileUtil.readList(REQUEST_FILE);
        LocalDate today = LocalDate.now();
        String requestId = String.format("MR-%d%02d%02d-%03d",
                today.getYear(), today.getMonthValue(), today.getDayOfMonth(), requestList.size() + 1);

        MaintenanceRequest newRequest = new MaintenanceRequest(requestId, owner.getOwnerId(), owner.getUnitNumber(),
                areaType, category, urgency, description, today, "Unit Owner", "Pending", "", null, "");
        requestList.add(newRequest);
        BinaryFileUtil.saveList(REQUEST_FILE, requestList);


        loadMyRequests();
        clearFields();
        messageLabel.setText("Request submitted successfully (ID: " + requestId + ")");
    }

    @FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        clearFields();
        messageLabel.setText("");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/sabbir_2520923_FXML/unitOwner/UnitOwnerDashboardView.fxml",
                "Unit Owner Dashboard");
    }

    private void loadMyRequests() {
        Owner owner = getLoggedInOwner();
        requestTable.getItems().clear();
        if (owner == null) {
            return;
        }
        ArrayList<MaintenanceRequest> requestList = BinaryFileUtil.readList(REQUEST_FILE);
        for (MaintenanceRequest request : requestList) {
            if (owner.getOwnerId().equals(request.getOwnerId())) {
                requestTable.getItems().add(request);
            }
        }
    }

    private void clearFields() {
        areaTypeCB.setValue(null);
        categoryCB.setValue(null);
        urgencyCB.setValue(null);
        descriptionTA.clear();
    }


    private Owner getLoggedInOwner() {
        UnitOwner unitOwner = (UnitOwner) SessionManager.getCurrentUser();
        ArrayList<Owner> ownerList = BinaryFileUtil.readList("BinFiles/Owner.bin");
        for (Owner owner : ownerList) {
            if (owner.getOwnerId().equals(unitOwner.getOwnerId())) {
                return owner;
            }
        }
        return null;
    }
}
