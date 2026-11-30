package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class FinanceDashboardController {
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;
    @FXML private ListView<String> noticeBoardListView;

    @FXML private Button billingManagementButton;
    @FXML private Button paymentVerificationButton;
    @FXML private Button outstandingBillsButton;
    @FXML private Button expenseManagementButton;
    @FXML private Button financialReportsButton;
    @FXML private Button lateFeeManagementButton;
    @FXML private Button transferClearanceButton;
    @FXML private Button vendorInvoicesButton;
    @FXML private Button changePasswordButton;
    @FXML private Button logoutButton;

    public FinanceDashboardController(Label welcomeLabel, Label roleLabel, ListView<String> noticeBoardListView, Button billingManagementButton, Button paymentVerificationButton, Button outstandingBillsButton, Button expenseManagementButton, Button financialReportsButton, Button lateFeeManagementButton, Button transferClearanceButton, Button vendorInvoicesButton, Button changePasswordButton, Button logoutButton) {
        this.welcomeLabel = welcomeLabel;
        this.roleLabel = roleLabel;
        this.noticeBoardListView = noticeBoardListView;
        this.billingManagementButton = billingManagementButton;
        this.paymentVerificationButton = paymentVerificationButton;
        this.outstandingBillsButton = outstandingBillsButton;
        this.expenseManagementButton = expenseManagementButton;
        this.financialReportsButton = financialReportsButton;
        this.lateFeeManagementButton = lateFeeManagementButton;
        this.transferClearanceButton = transferClearanceButton;
        this.vendorInvoicesButton = vendorInvoicesButton;
        this.changePasswordButton = changePasswordButton;
        this.logoutButton = logoutButton;
    }

    public Label getWelcomeLabel() {
        return welcomeLabel;
    }

    public void setWelcomeLabel(Label welcomeLabel) {
        this.welcomeLabel = welcomeLabel;
    }

    public Label getRoleLabel() {
        return roleLabel;
    }

    public void setRoleLabel(Label roleLabel) {
        this.roleLabel = roleLabel;
    }

    public ListView<String> getNoticeBoardListView() {
        return noticeBoardListView;
    }

    public void setNoticeBoardListView(ListView<String> noticeBoardListView) {
        this.noticeBoardListView = noticeBoardListView;
    }

    public Button getBillingManagementButton() {
        return billingManagementButton;
    }

    public void setBillingManagementButton(Button billingManagementButton) {
        this.billingManagementButton = billingManagementButton;
    }

    public Button getPaymentVerificationButton() {
        return paymentVerificationButton;
    }

    public void setPaymentVerificationButton(Button paymentVerificationButton) {
        this.paymentVerificationButton = paymentVerificationButton;
    }

    public Button getOutstandingBillsButton() {
        return outstandingBillsButton;
    }

    public void setOutstandingBillsButton(Button outstandingBillsButton) {
        this.outstandingBillsButton = outstandingBillsButton;
    }

    public Button getExpenseManagementButton() {
        return expenseManagementButton;
    }

    public void setExpenseManagementButton(Button expenseManagementButton) {
        this.expenseManagementButton = expenseManagementButton;
    }

    public Button getFinancialReportsButton() {
        return financialReportsButton;
    }

    public void setFinancialReportsButton(Button financialReportsButton) {
        this.financialReportsButton = financialReportsButton;
    }

    public Button getLateFeeManagementButton() {
        return lateFeeManagementButton;
    }

    public void setLateFeeManagementButton(Button lateFeeManagementButton) {
        this.lateFeeManagementButton = lateFeeManagementButton;
    }

    public Button getTransferClearanceButton() {
        return transferClearanceButton;
    }

    public void setTransferClearanceButton(Button transferClearanceButton) {
        this.transferClearanceButton = transferClearanceButton;
    }

    public Button getVendorInvoicesButton() {
        return vendorInvoicesButton;
    }

    public void setVendorInvoicesButton(Button vendorInvoicesButton) {
        this.vendorInvoicesButton = vendorInvoicesButton;
    }

    public Button getChangePasswordButton() {
        return changePasswordButton;
    }

    public void setChangePasswordButton(Button changePasswordButton) {
        this.changePasswordButton = changePasswordButton;
    }

    public Button getLogoutButton() {
        return logoutButton;
    }

    public void setLogoutButton(Button logoutButton) {
        this.logoutButton = logoutButton;
    }

    @Override
    public String toString() {
        return "FinanceDashboardController{" +
                "welcomeLabel=" + welcomeLabel +
                ", roleLabel=" + roleLabel +
                ", noticeBoardListView=" + noticeBoardListView +
                ", billingManagementButton=" + billingManagementButton +
                ", paymentVerificationButton=" + paymentVerificationButton +
                ", outstandingBillsButton=" + outstandingBillsButton +
                ", expenseManagementButton=" + expenseManagementButton +
                ", financialReportsButton=" + financialReportsButton +
                ", lateFeeManagementButton=" + lateFeeManagementButton +
                ", transferClearanceButton=" + transferClearanceButton +
                ", vendorInvoicesButton=" + vendorInvoicesButton +
                ", changePasswordButton=" + changePasswordButton +
                ", logoutButton=" + logoutButton +
                '}';
    }
}