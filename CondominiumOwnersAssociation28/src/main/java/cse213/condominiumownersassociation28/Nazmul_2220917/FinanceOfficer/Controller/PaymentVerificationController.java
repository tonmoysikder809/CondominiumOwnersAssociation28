package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PaymentVerificationController {
    @FXML private TableView<?> pendingPaymentsTableView;

    @FXML private Label transactionIdLabel;
    @FXML private Label paymentMethodLabel;
    @FXML private Label paidAmountLabel;
    @FXML private Label receiptReferenceLabel;
    @FXML private Label billTotalAmountLabel;
    @FXML private Label statusLabel;

    @FXML private TextField rejectionReasonField;

    @FXML private Button approvePaymentButton;
    @FXML private Button rejectPaymentButton;
    @FXML private Button backButton;

    public PaymentVerificationController(TableView<?> pendingPaymentsTableView, Label transactionIdLabel, Label paymentMethodLabel, Label paidAmountLabel, Label receiptReferenceLabel, Label billTotalAmountLabel, Label statusLabel, TextField rejectionReasonField, Button approvePaymentButton, Button rejectPaymentButton, Button backButton) {
        this.pendingPaymentsTableView = pendingPaymentsTableView;
        this.transactionIdLabel = transactionIdLabel;
        this.paymentMethodLabel = paymentMethodLabel;
        this.paidAmountLabel = paidAmountLabel;
        this.receiptReferenceLabel = receiptReferenceLabel;
        this.billTotalAmountLabel = billTotalAmountLabel;
        this.statusLabel = statusLabel;
        this.rejectionReasonField = rejectionReasonField;
        this.approvePaymentButton = approvePaymentButton;
        this.rejectPaymentButton = rejectPaymentButton;
        this.backButton = backButton;
    }

    public TableView<?> getPendingPaymentsTableView() {
        return pendingPaymentsTableView;
    }

    public void setPendingPaymentsTableView(TableView<?> pendingPaymentsTableView) {
        this.pendingPaymentsTableView = pendingPaymentsTableView;
    }

    public Label getTransactionIdLabel() {
        return transactionIdLabel;
    }

    public void setTransactionIdLabel(Label transactionIdLabel) {
        this.transactionIdLabel = transactionIdLabel;
    }

    public Label getPaymentMethodLabel() {
        return paymentMethodLabel;
    }

    public void setPaymentMethodLabel(Label paymentMethodLabel) {
        this.paymentMethodLabel = paymentMethodLabel;
    }

    public Label getPaidAmountLabel() {
        return paidAmountLabel;
    }

    public void setPaidAmountLabel(Label paidAmountLabel) {
        this.paidAmountLabel = paidAmountLabel;
    }

    public Label getReceiptReferenceLabel() {
        return receiptReferenceLabel;
    }

    public void setReceiptReferenceLabel(Label receiptReferenceLabel) {
        this.receiptReferenceLabel = receiptReferenceLabel;
    }

    public Label getBillTotalAmountLabel() {
        return billTotalAmountLabel;
    }

    public void setBillTotalAmountLabel(Label billTotalAmountLabel) {
        this.billTotalAmountLabel = billTotalAmountLabel;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public TextField getRejectionReasonField() {
        return rejectionReasonField;
    }

    public void setRejectionReasonField(TextField rejectionReasonField) {
        this.rejectionReasonField = rejectionReasonField;
    }

    public Button getApprovePaymentButton() {
        return approvePaymentButton;
    }

    public void setApprovePaymentButton(Button approvePaymentButton) {
        this.approvePaymentButton = approvePaymentButton;
    }

    public Button getRejectPaymentButton() {
        return rejectPaymentButton;
    }

    public void setRejectPaymentButton(Button rejectPaymentButton) {
        this.rejectPaymentButton = rejectPaymentButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    @Override
    public String toString() {
        return "PaymentVerificationController{" +
                "pendingPaymentsTableView=" + pendingPaymentsTableView +
                ", transactionIdLabel=" + transactionIdLabel +
                ", paymentMethodLabel=" + paymentMethodLabel +
                ", paidAmountLabel=" + paidAmountLabel +
                ", receiptReferenceLabel=" + receiptReferenceLabel +
                ", billTotalAmountLabel=" + billTotalAmountLabel +
                ", statusLabel=" + statusLabel +
                ", rejectionReasonField=" + rejectionReasonField +
                ", approvePaymentButton=" + approvePaymentButton +
                ", rejectPaymentButton=" + rejectPaymentButton +
                ", backButton=" + backButton +
                '}';
    }
}
