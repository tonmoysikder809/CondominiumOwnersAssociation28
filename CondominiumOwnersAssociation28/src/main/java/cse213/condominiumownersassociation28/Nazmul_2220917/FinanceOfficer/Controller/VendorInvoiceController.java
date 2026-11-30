package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class VendorInvoiceController {
    @FXML private TableView<?> workOrdersTableView;

    @FXML private Label vendorNameLabel;
    @FXML private Label awardedAmountLabel;
    @FXML private Label statusLabel;

    @FXML private TextField invoiceNumberField;
    @FXML private TextField invoiceAmountField;
    @FXML private TextField rejectionReasonField;

    @FXML private DatePicker invoiceDatePicker;

    @FXML private Button verifyInvoiceButton;
    @FXML private Button rejectInvoiceButton;
    @FXML private Button backButton;

    public VendorInvoiceController(TableView<?> workOrdersTableView, Label vendorNameLabel, Label awardedAmountLabel, Label statusLabel, TextField invoiceNumberField, TextField invoiceAmountField, TextField rejectionReasonField, DatePicker invoiceDatePicker, Button verifyInvoiceButton, Button rejectInvoiceButton, Button backButton) {
        this.workOrdersTableView = workOrdersTableView;
        this.vendorNameLabel = vendorNameLabel;
        this.awardedAmountLabel = awardedAmountLabel;
        this.statusLabel = statusLabel;
        this.invoiceNumberField = invoiceNumberField;
        this.invoiceAmountField = invoiceAmountField;
        this.rejectionReasonField = rejectionReasonField;
        this.invoiceDatePicker = invoiceDatePicker;
        this.verifyInvoiceButton = verifyInvoiceButton;
        this.rejectInvoiceButton = rejectInvoiceButton;
        this.backButton = backButton;
    }

    public TableView<?> getWorkOrdersTableView() {
        return workOrdersTableView;
    }

    public void setWorkOrdersTableView(TableView<?> workOrdersTableView) {
        this.workOrdersTableView = workOrdersTableView;
    }

    public Label getVendorNameLabel() {
        return vendorNameLabel;
    }

    public void setVendorNameLabel(Label vendorNameLabel) {
        this.vendorNameLabel = vendorNameLabel;
    }

    public Label getAwardedAmountLabel() {
        return awardedAmountLabel;
    }

    public void setAwardedAmountLabel(Label awardedAmountLabel) {
        this.awardedAmountLabel = awardedAmountLabel;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public TextField getInvoiceNumberField() {
        return invoiceNumberField;
    }

    public void setInvoiceNumberField(TextField invoiceNumberField) {
        this.invoiceNumberField = invoiceNumberField;
    }

    public TextField getInvoiceAmountField() {
        return invoiceAmountField;
    }

    public void setInvoiceAmountField(TextField invoiceAmountField) {
        this.invoiceAmountField = invoiceAmountField;
    }

    public TextField getRejectionReasonField() {
        return rejectionReasonField;
    }

    public void setRejectionReasonField(TextField rejectionReasonField) {
        this.rejectionReasonField = rejectionReasonField;
    }

    public DatePicker getInvoiceDatePicker() {
        return invoiceDatePicker;
    }

    public void setInvoiceDatePicker(DatePicker invoiceDatePicker) {
        this.invoiceDatePicker = invoiceDatePicker;
    }

    public Button getVerifyInvoiceButton() {
        return verifyInvoiceButton;
    }

    public void setVerifyInvoiceButton(Button verifyInvoiceButton) {
        this.verifyInvoiceButton = verifyInvoiceButton;
    }

    public Button getRejectInvoiceButton() {
        return rejectInvoiceButton;
    }

    public void setRejectInvoiceButton(Button rejectInvoiceButton) {
        this.rejectInvoiceButton = rejectInvoiceButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    @Override
    public String toString() {
        return "VendorInvoiceController{" +
                "workOrdersTableView=" + workOrdersTableView +
                ", vendorNameLabel=" + vendorNameLabel +
                ", awardedAmountLabel=" + awardedAmountLabel +
                ", statusLabel=" + statusLabel +
                ", invoiceNumberField=" + invoiceNumberField +
                ", invoiceAmountField=" + invoiceAmountField +
                ", rejectionReasonField=" + rejectionReasonField +
                ", invoiceDatePicker=" + invoiceDatePicker +
                ", verifyInvoiceButton=" + verifyInvoiceButton +
                ", rejectInvoiceButton=" + rejectInvoiceButton +
                ", backButton=" + backButton +
                '}';
    }
}


