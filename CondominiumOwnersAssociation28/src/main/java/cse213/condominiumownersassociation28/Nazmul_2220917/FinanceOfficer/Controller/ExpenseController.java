package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ExpenseController {
    @FXML private ComboBox<String> paymentTypeComboBox;
    @FXML private ComboBox<String> categoryComboBox;
    @FXML private ComboBox<?> verifiedInvoiceComboBox;
    @FXML private ComboBox<String> paymentMethodComboBox;

    @FXML private TextField vendorField;
    @FXML private TextField amountField;
    @FXML private TextField paymentReferenceField;
    @FXML private TextField remarksField;

    @FXML private DatePicker paymentDatePicker;
    @FXML private Label statusLabel;

    @FXML private Button saveExpenseButton;
    @FXML private Button backButton;

    @FXML private TableView<?> expensesTableView;

    public ExpenseController(ComboBox<String> paymentTypeComboBox, ComboBox<String> categoryComboBox, ComboBox<?> verifiedInvoiceComboBox, ComboBox<String> paymentMethodComboBox, TextField vendorField, TextField amountField, TextField paymentReferenceField, TextField remarksField, DatePicker paymentDatePicker, Label statusLabel, Button saveExpenseButton, Button backButton, TableView<?> expensesTableView) {
        this.paymentTypeComboBox = paymentTypeComboBox;
        this.categoryComboBox = categoryComboBox;
        this.verifiedInvoiceComboBox = verifiedInvoiceComboBox;
        this.paymentMethodComboBox = paymentMethodComboBox;
        this.vendorField = vendorField;
        this.amountField = amountField;
        this.paymentReferenceField = paymentReferenceField;
        this.remarksField = remarksField;
        this.paymentDatePicker = paymentDatePicker;
        this.statusLabel = statusLabel;
        this.saveExpenseButton = saveExpenseButton;
        this.backButton = backButton;
        this.expensesTableView = expensesTableView;
    }

    public ComboBox<String> getPaymentTypeComboBox() {
        return paymentTypeComboBox;
    }

    public void setPaymentTypeComboBox(ComboBox<String> paymentTypeComboBox) {
        this.paymentTypeComboBox = paymentTypeComboBox;
    }

    public ComboBox<String> getCategoryComboBox() {
        return categoryComboBox;
    }

    public void setCategoryComboBox(ComboBox<String> categoryComboBox) {
        this.categoryComboBox = categoryComboBox;
    }

    public ComboBox<?> getVerifiedInvoiceComboBox() {
        return verifiedInvoiceComboBox;
    }

    public void setVerifiedInvoiceComboBox(ComboBox<?> verifiedInvoiceComboBox) {
        this.verifiedInvoiceComboBox = verifiedInvoiceComboBox;
    }

    public ComboBox<String> getPaymentMethodComboBox() {
        return paymentMethodComboBox;
    }

    public void setPaymentMethodComboBox(ComboBox<String> paymentMethodComboBox) {
        this.paymentMethodComboBox = paymentMethodComboBox;
    }

    public TextField getVendorField() {
        return vendorField;
    }

    public void setVendorField(TextField vendorField) {
        this.vendorField = vendorField;
    }

    public TextField getAmountField() {
        return amountField;
    }

    public void setAmountField(TextField amountField) {
        this.amountField = amountField;
    }

    public TextField getPaymentReferenceField() {
        return paymentReferenceField;
    }

    public void setPaymentReferenceField(TextField paymentReferenceField) {
        this.paymentReferenceField = paymentReferenceField;
    }

    public TextField getRemarksField() {
        return remarksField;
    }

    public void setRemarksField(TextField remarksField) {
        this.remarksField = remarksField;
    }

    public DatePicker getPaymentDatePicker() {
        return paymentDatePicker;
    }

    public void setPaymentDatePicker(DatePicker paymentDatePicker) {
        this.paymentDatePicker = paymentDatePicker;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public Button getSaveExpenseButton() {
        return saveExpenseButton;
    }

    public void setSaveExpenseButton(Button saveExpenseButton) {
        this.saveExpenseButton = saveExpenseButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    public TableView<?> getExpensesTableView() {
        return expensesTableView;
    }

    public void setExpensesTableView(TableView<?> expensesTableView) {
        this.expensesTableView = expensesTableView;
    }

    @Override
    public String toString() {
        return "ExpenseController{" +
                "paymentTypeComboBox=" + paymentTypeComboBox +
                ", categoryComboBox=" + categoryComboBox +
                ", verifiedInvoiceComboBox=" + verifiedInvoiceComboBox +
                ", paymentMethodComboBox=" + paymentMethodComboBox +
                ", vendorField=" + vendorField +
                ", amountField=" + amountField +
                ", paymentReferenceField=" + paymentReferenceField +
                ", remarksField=" + remarksField +
                ", paymentDatePicker=" + paymentDatePicker +
                ", statusLabel=" + statusLabel +
                ", saveExpenseButton=" + saveExpenseButton +
                ", backButton=" + backButton +
                ", expensesTableView=" + expensesTableView +
                '}';
    }
}
