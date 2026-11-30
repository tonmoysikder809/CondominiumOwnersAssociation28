package cse213.condominiumownersassociation28.Sabbir_2520923.UnitOwner.Controller;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Bill;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Owner;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Payment;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.UnitOwner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DownloadMoneyReceiptController {

    @FXML
    private TableView<Payment> paymentTable;
    @FXML
    private TableColumn<Payment, String> paymentIdTC;
    @FXML
    private TableColumn<Payment, String> billIdTC;
    @FXML
    private TableColumn<Payment, Double> amountTC;
    @FXML
    private TableColumn<Payment, LocalDate> paymentDateTC;
    @FXML
    private TableColumn<Payment, String> statusTC;
    @FXML
    private Label paymentIdLabel;
    @FXML
    private Label billIdLabel;
    @FXML
    private Label amountLabel;
    @FXML
    private Label methodLabel;
    @FXML
    private Label transactionIdLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private Label messageLabel;

    private final String PAYMENT_FILE = "BinFiles/Payment.bin";


    @FXML
    public void initialize() {
        paymentIdTC.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        billIdTC.setCellValueFactory(new PropertyValueFactory<>("billId"));
        amountTC.setCellValueFactory(new PropertyValueFactory<>("amount"));
        paymentDateTC.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        Owner owner = getLoggedInOwner();
        if (owner == null) {
            return;
        }
        ArrayList<Payment> paymentList = BinaryFileUtil.readList(PAYMENT_FILE);
        for (Payment payment : paymentList) {
            if (payment.getUnitNumber().equals(owner.getUnitNumber())) {
                paymentTable.getItems().add(payment);
            }
        }
    }


    @FXML
    public void paymentTableOnMouseClicked(MouseEvent mouseEvent) {
        Payment selected = paymentTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        paymentIdLabel.setText(selected.getPaymentId());
        billIdLabel.setText(selected.getBillId());
        amountLabel.setText(String.valueOf(selected.getAmount()));
        methodLabel.setText(selected.getPaymentMethod());
        transactionIdLabel.setText(selected.getTransactionId());
        statusLabel.setText(selected.getStatus());
    }

    @FXML
    public void downloadReceiptButtonOnAction(ActionEvent actionEvent) {
        Payment selected = paymentTable.getSelectionModel().getSelectedItem();


        if (selected == null) {
            messageLabel.setText("Please select a payment record");
            return;
        }


        Payment payment = null;
        ArrayList<Payment> paymentList = BinaryFileUtil.readList(PAYMENT_FILE);
        for (Payment p : paymentList) {
            if (p.getPaymentId().equals(selected.getPaymentId())) {
                payment = p;
            }
        }
        if (payment == null || !payment.getStatus().equals("Verified")) {
            messageLabel.setText("Receipt available after verification");
            return;
        }


        Owner owner = getLoggedInOwner();
        String ownerName = "";
        if (owner != null) {
            ownerName = owner.getName();
        }

        String billMonth = "";
        ArrayList<Bill> billList = BinaryFileUtil.readList("BinFiles/Bill.bin");
        for (Bill bill : billList) {
            if (bill.getBillId().equals(payment.getBillId())) {
                billMonth = bill.getBillingMonth();
            }
        }

        String receiptNo = "RCPT-" + payment.getPaymentId();
        String fileName = "receipt_" + receiptNo + ".txt";

        File reportsFolder = new File("reports");
        if (!reportsFolder.exists()) {
            reportsFolder.mkdir();
        }

        try {
            FileWriter writer = new FileWriter(new File(reportsFolder, fileName));
            writer.write("Condominium Owners Association\n");
            writer.write("Official Money Receipt\n");
            writer.write("----------------------------------------\n");
            writer.write("Receipt Number    : " + receiptNo + "\n");
            writer.write("Owner Name        : " + ownerName + "\n");
            writer.write("Unit Number       : " + payment.getUnitNumber() + "\n");
            writer.write("Bill Month        : " + billMonth + "\n");
            writer.write("Paid Amount       : " + payment.getAmount() + "\n");
            writer.write("Payment Method    : " + payment.getPaymentMethod() + "\n");
            writer.write("Transaction ID    : " + payment.getTransactionId() + "\n");
            writer.write("Verification Date : " + payment.getVerificationDate() + "\n");
            writer.close();
        } catch (IOException e) {
            messageLabel.setText("Unable to generate receipt file. Please try again");
            return;
        }


        messageLabel.setText("Receipt downloaded (" + fileName + ")");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Sabbir_2520923_View/UnitOwnerView/UnitOwnerDashboardView.fxml",
                "Unit Owner Dashboard");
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
