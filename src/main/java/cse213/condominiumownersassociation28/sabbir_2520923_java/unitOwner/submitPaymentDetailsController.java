package cse213.condominiumownersassociation28.sabbir_2520923_java.unitOwner;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Bill;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Owner;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser.Payment;
import cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.user.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.time.LocalDate;
import java.util.ArrayList;


public class SubmitPaymentDetailsController {

    @FXML
    private TableView<Bill> billTable;
    @FXML
    private TableColumn<Bill, String> billIdTC;
    @FXML
    private TableColumn<Bill, String> billingMonthTC;
    @FXML
    private TableColumn<Bill, Double> totalAmountTC;
    @FXML
    private TableColumn<Bill, LocalDate> dueDateTC;
    @FXML
    private TableColumn<Bill, String> statusTC;
    @FXML
    private Label billIdLabel;
    @FXML
    private Label billingMonthLabel;
    @FXML
    private Label totalAmountLabel;
    @FXML
    private Label dueDateLabel;
    @FXML
    private ComboBox<String> paymentMethodCB;
    @FXML
    private TextField transactionIdTF;
    @FXML
    private Label messageLabel;

    private final String BILL_FILE = "BinFiles/Bill.bin";
    private final String PAYMENT_FILE = "BinFiles/Payment.bin";


    @FXML
    public void initialize() {
        billIdTC.setCellValueFactory(new PropertyValueFactory<>("billId"));
        billingMonthTC.setCellValueFactory(new PropertyValueFactory<>("billingMonth"));
        totalAmountTC.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        dueDateTC.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        paymentMethodCB.getItems().addAll("Bank Transfer", "bKash", "Nagad", "Cash");
        loadMyBills();
    }


    @FXML
    public void billTableOnMouseClicked(MouseEvent mouseEvent) {
        Bill selected = billTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        billIdLabel.setText(selected.getBillId());
        billingMonthLabel.setText(selected.getBillingMonth());
        totalAmountLabel.setText(String.valueOf(selected.getTotalAmount()));
        dueDateLabel.setText(String.valueOf(selected.getDueDate()));
    }

    @FXML
    public void submitPaymentButtonOnAction(ActionEvent actionEvent) {
        Bill selected = billTable.getSelectionModel().getSelectedItem();
        String paymentMethod = paymentMethodCB.getValue();
        String transactionId = transactionIdTF.getText().trim();


        if (selected == null || !selected.getStatus().equals("Unpaid")) {
            messageLabel.setText("Please select an unpaid bill.");
            return;
        }
        if (paymentMethod == null) {
            messageLabel.setText("Please select a payment method.");
            return;
        }
        if (!transactionId.matches("[A-Za-z0-9-]{4,40}")) {
            messageLabel.setText("Valid Transaction ID is required.");
            return;
        }


        ArrayList<Bill> billList = BinaryFileUtil.readList(BILL_FILE);
        Bill billToUpdate = null;
        for (Bill bill : billList) {
            if (bill.getBillId().equals(selected.getBillId())) {
                billToUpdate = bill;
            }
        }

        ArrayList<Payment> paymentList = BinaryFileUtil.readList(PAYMENT_FILE);
        boolean transactionIdUsed = false;
        for (Payment payment : paymentList) {
            if (payment.getTransactionId().equalsIgnoreCase(transactionId)) {
                transactionIdUsed = true;
            }
        }

        if (billToUpdate == null || !billToUpdate.getStatus().equals("Unpaid") || transactionIdUsed) {
            messageLabel.setText("Submission blocked: Bill already submitted or Transaction ID already used");
            loadMyBills();
            return;
        }


        Owner owner = getLoggedInOwner();
        String ownerId = "";
        if (owner != null) {
            ownerId = owner.getOwnerId();
        }
        String paymentId = String.format("PAY-%03d", paymentList.size() + 1);
        Payment newPayment = new Payment(paymentId, billToUpdate.getBillId(), ownerId, billToUpdate.getUnitNumber(),
                billToUpdate.getTotalAmount(), paymentMethod, transactionId, LocalDate.now(), "Pending Verification", null);
        paymentList.add(newPayment);
        BinaryFileUtil.saveList(PAYMENT_FILE, paymentList);

        billToUpdate.setStatus("Pending Verification");
        BinaryFileUtil.saveList(BILL_FILE, billList);


        loadMyBills();
        paymentMethodCB.setValue(null);
        transactionIdTF.clear();
        billIdLabel.setText("-");
        billingMonthLabel.setText("-");
        totalAmountLabel.setText("-");
        dueDateLabel.setText("-");
        messageLabel.setText("Payment submitted for verification");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/sabbir_2520923_FXML/unitOwner/UnitOwnerDashboardView.fxml",
                "Unit Owner Dashboard");
    }

    private void loadMyBills() {
        Owner owner = getLoggedInOwner();
        billTable.getItems().clear();
        if (owner == null) {
            return;
        }
        ArrayList<Bill> billList = BinaryFileUtil.readList(BILL_FILE);
        for (Bill bill : billList) {
            if (bill.getUnitId().equals(owner.getUnitId())) {
                billTable.getItems().add(bill);
            }
        }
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
