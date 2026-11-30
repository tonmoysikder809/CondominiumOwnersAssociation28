package cse213.condominiumownersassociation28.Sabbir_2520923.UnitOwner.Controller;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Bill;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.MoveRequest;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Owner;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.time.LocalDate;
import java.util.ArrayList;


public class RequestMoveDateController {

    @FXML
    private ComboBox<String> moveTypeCB;
    @FXML
    private DatePicker preferredDateDP;
    @FXML
    private ComboBox<String> timeSlotCB;
    @FXML
    private Label messageLabel;

    private final String MOVE_FILE = "BinFiles/MoveRequest.bin";
    @FXML
    public void initialize() {
        moveTypeCB.getItems().addAll("Move-In", "Move-Out");
        timeSlotCB.getItems().addAll("Morning", "Afternoon");
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
        String moveType = moveTypeCB.getValue();
        LocalDate preferredDate = preferredDateDP.getValue();
        String timeSlot = timeSlotCB.getValue();


        if (moveType == null) {
            messageLabel.setText("Please select Move-In or Move-Out.");
            return;
        }
        if (preferredDate == null || preferredDate.isBefore(LocalDate.now())) {
            messageLabel.setText("Preferred Date cannot be in the past.");
            return;
        }
        if (timeSlot == null) {
            messageLabel.setText("Please select a time slot.");
            return;
        }


        Owner owner = getLoggedInOwner();
        if (owner == null || !owner.getStatus().equals("Active")) {
            messageLabel.setText("Submission blocked: Owner account is inactive");
            return;
        }

        ArrayList<Bill> billList = BinaryFileUtil.readList("BinFiles/Bill.bin");
        for (Bill bill : billList) {
            if (bill.getUnitId().equals(owner.getUnitId()) && bill.getStatus().equals("Unpaid")) {
                messageLabel.setText("Unpaid dues must be cleared");
                return;
            }
        }

        ArrayList<MoveRequest> moveList = BinaryFileUtil.readList(MOVE_FILE);
        for (MoveRequest move : moveList) {
            if (move.getStatus().equals("Approved")
                    && move.getPreferredDate().equals(preferredDate)
                    && move.getTimeSlot().equals(timeSlot)) {
                messageLabel.setText("Selected date and slot are already booked");
                return;
            }
        }


        String moveRequestId = String.format("MOV-%03d", moveList.size() + 1);
        MoveRequest newMove = new MoveRequest(moveRequestId, owner.getOwnerId(), owner.getUnitNumber(),
                moveType, preferredDate, timeSlot, "Pending");
        moveList.add(newMove);
        BinaryFileUtil.saveList(MOVE_FILE, moveList);


        clearFields();
        messageLabel.setText("Move request submitted successfully (ID: " + moveRequestId + ")");
    }

    @FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        clearFields();
        messageLabel.setText("");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/UnitOwnerDashboardView.fxml",
                "Unit Owner Dashboard");
    }

    private void clearFields() {
        moveTypeCB.setValue(null);
        preferredDateDP.setValue(null);
        timeSlotCB.setValue(null);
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
