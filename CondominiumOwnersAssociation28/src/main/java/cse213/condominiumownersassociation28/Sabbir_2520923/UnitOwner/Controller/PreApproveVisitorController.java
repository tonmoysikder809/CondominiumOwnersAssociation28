package cse213.condominiumownersassociation28.Sabbir_2520923.UnitOwner.Controller;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Owner;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.VisitorPreApproval;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;


public class PreApproveVisitorController {

    @FXML
    private TextField visitorNameTF;
    @FXML
    private TextField phoneTF;
    @FXML
    private DatePicker visitDateDP;
    @FXML
    private ComboBox<String> purposeCB;
    @FXML
    private Label passCodeLabel;
    @FXML
    private Label messageLabel;

    private final String VISITOR_FILE = "BinFiles/VisitorPreApproval.bin";


    @FXML
    public void initialize() {
        purposeCB.getItems().addAll("Family Visit", "Friend Visit", "Delivery", "Service / Repair", "Other");
    }

    @FXML
    public void approveButtonOnAction(ActionEvent actionEvent) {
        String visitorName = visitorNameTF.getText().trim();
        String phone = phoneTF.getText().trim();
        LocalDate visitDate = visitDateDP.getValue();
        String purpose = purposeCB.getValue();


        if (!visitorName.matches("[A-Za-z .-]{3,50}")) {
            messageLabel.setText("Valid Visitor Name is required.");
            return;
        }
        if (!phone.matches("\\d{11}")) {
            messageLabel.setText("Valid 11-digit phone number is required.");
            return;
        }
        if (visitDate == null || visitDate.isBefore(LocalDate.now())) {
            messageLabel.setText("Visit Date cannot be in the past.");
            return;
        }
        if (purpose == null) {
            messageLabel.setText("Please select the purpose of visit.");
            return;
        }


        Owner owner = getLoggedInOwner();
        if (owner == null || !owner.getStatus().equals("Active")) {
            messageLabel.setText("Approval blocked: Owner account is inactive");
            return;
        }

        ArrayList<VisitorPreApproval> visitorList = BinaryFileUtil.readList(VISITOR_FILE);
        for (VisitorPreApproval visitor : visitorList) {
            if (visitor.getStatus().equals("Active")
                    && visitor.getUnitNumber().equals(owner.getUnitNumber())
                    && visitor.getVisitorName().equalsIgnoreCase(visitorName)
                    && visitor.getVisitDate().equals(visitDate)) {
                messageLabel.setText("Duplicate pre-approval: This visitor is already pre-approved for the selected date");
                return;
            }
        }


        String passCode = String.format("VP-%04d", visitorList.size() + 1);
        VisitorPreApproval newVisitor = new VisitorPreApproval(passCode, owner.getOwnerId(), owner.getUnitNumber(),
                visitorName, phone, visitDate, purpose, "Active");
        visitorList.add(newVisitor);
        BinaryFileUtil.saveList(VISITOR_FILE, visitorList);

        passCodeLabel.setText(passCode);
        clearFields();
        messageLabel.setText("Visitor pre-approved. Pass Code: " + passCode);
    }

    @FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        clearFields();
        passCodeLabel.setText("-");
        messageLabel.setText("");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/UnitOwnerDashboardView.fxml",
                "Unit Owner Dashboard");
    }

    private void clearFields() {
        visitorNameTF.clear();
        phoneTF.clear();
        visitDateDP.setValue(null);
        purposeCB.setValue(null);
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
