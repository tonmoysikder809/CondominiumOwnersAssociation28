package cse213.condominiumownersassociation28.sabbir_2520923_java.unitOwner;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Owner;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.OwnershipTransfer;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.user.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;

public class ApplyOwnershipTransferController {

    @FXML
    private Label unitNumberLabel;
    @FXML
    private TextField buyerNameTF;
    @FXML
    private TextField buyerPhoneTF;
    @FXML
    private TextField buyerNidTF;
    @FXML
    private DatePicker transferDateDP;
    @FXML
    private Label messageLabel;

    private final String TRANSFER_FILE = "BinFiles/OwnershipTransfer.bin";

    @FXML
    public void initialize() {
        Owner owner = getLoggedInOwner();
        if (owner != null) {
            unitNumberLabel.setText(owner.getUnitNumber());
        }
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
        String buyerName = buyerNameTF.getText().trim();
        String buyerPhone = buyerPhoneTF.getText().trim();
        String buyerNid = buyerNidTF.getText().trim();
        LocalDate transferDate = transferDateDP.getValue();


        if (!buyerName.matches("[A-Za-z ]{3,60}")) {
            messageLabel.setText("Buyer Name is required.");
            return;
        }
        if (!buyerPhone.matches("\\d{11}")) {
            messageLabel.setText("Valid 11-digit phone number is required.");
            return;
        }
        if (!buyerNid.matches("\\d{10}|\\d{13}|\\d{17}")) {
            messageLabel.setText("Valid Buyer NID is required.");
            return;
        }
        if (transferDate == null || transferDate.isBefore(LocalDate.now())) {
            messageLabel.setText("Transfer Date cannot be in the past.");
            return;
        }

        Owner owner = getLoggedInOwner();
        if (owner == null || !owner.getStatus().equals("Active")) {
            messageLabel.setText("Submission blocked: Owner account is inactive");
            return;
        }

        ArrayList<OwnershipTransfer> transferList = BinaryFileUtil.readList(TRANSFER_FILE);
        for (OwnershipTransfer transfer : transferList) {
            if (transfer.getUnitId().equals(owner.getUnitId()) && transfer.getStatus().equals("Pending")) {
                messageLabel.setText("An ownership transfer application is already pending for this unit");
                return;
            }
        }


        String applicationId = String.format("TRF-%03d", transferList.size() + 1);
        OwnershipTransfer newTransfer = new OwnershipTransfer(applicationId, owner.getUnitId(), owner.getUnitNumber(),
                owner.getOwnerId(), owner.getName(), buyerName, buyerPhone, buyerNid, transferDate,
                "Pending", "", null);
        transferList.add(newTransfer);
        BinaryFileUtil.saveList(TRANSFER_FILE, transferList);


        clearFields();
        messageLabel.setText("Application submitted successfully (ID: " + applicationId + ")");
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

    private void clearFields() {
        buyerNameTF.clear();
        buyerPhoneTF.clear();
        buyerNidTF.clear();
        transferDateDP.setValue(null);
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
