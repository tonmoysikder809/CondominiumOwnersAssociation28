package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class TransferClearanceController {
    @FXML private TableView<?> transferApplicationsTableView;

    @FXML private Label unpaidBillsTotalLabel;
    @FXML private Label pendingChargesTotalLabel;
    @FXML private Label clearanceStatusLabel;
    @FXML private Label statusLabel;

    @FXML private TextField clearanceRemarksField;

    @FXML private Button confirmClearanceResultButton;
    @FXML private Button backButton;

    public TransferClearanceController(TableView<?> transferApplicationsTableView, Label unpaidBillsTotalLabel, Label pendingChargesTotalLabel, Label clearanceStatusLabel, Label statusLabel, TextField clearanceRemarksField, Button confirmClearanceResultButton, Button backButton) {
        this.transferApplicationsTableView = transferApplicationsTableView;
        this.unpaidBillsTotalLabel = unpaidBillsTotalLabel;
        this.pendingChargesTotalLabel = pendingChargesTotalLabel;
        this.clearanceStatusLabel = clearanceStatusLabel;
        this.statusLabel = statusLabel;
        this.clearanceRemarksField = clearanceRemarksField;
        this.confirmClearanceResultButton = confirmClearanceResultButton;
        this.backButton = backButton;
    }

    public TableView<?> getTransferApplicationsTableView() {
        return transferApplicationsTableView;
    }

    public void setTransferApplicationsTableView(TableView<?> transferApplicationsTableView) {
        this.transferApplicationsTableView = transferApplicationsTableView;
    }

    public Label getUnpaidBillsTotalLabel() {
        return unpaidBillsTotalLabel;
    }

    public void setUnpaidBillsTotalLabel(Label unpaidBillsTotalLabel) {
        this.unpaidBillsTotalLabel = unpaidBillsTotalLabel;
    }

    public Label getPendingChargesTotalLabel() {
        return pendingChargesTotalLabel;
    }

    public void setPendingChargesTotalLabel(Label pendingChargesTotalLabel) {
        this.pendingChargesTotalLabel = pendingChargesTotalLabel;
    }

    public Label getClearanceStatusLabel() {
        return clearanceStatusLabel;
    }

    public void setClearanceStatusLabel(Label clearanceStatusLabel) {
        this.clearanceStatusLabel = clearanceStatusLabel;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public TextField getClearanceRemarksField() {
        return clearanceRemarksField;
    }

    public void setClearanceRemarksField(TextField clearanceRemarksField) {
        this.clearanceRemarksField = clearanceRemarksField;
    }

    public Button getConfirmClearanceResultButton() {
        return confirmClearanceResultButton;
    }

    public void setConfirmClearanceResultButton(Button confirmClearanceResultButton) {
        this.confirmClearanceResultButton = confirmClearanceResultButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    @Override
    public String toString() {
        return "TransferClearanceController{" +
                "transferApplicationsTableView=" + transferApplicationsTableView +
                ", unpaidBillsTotalLabel=" + unpaidBillsTotalLabel +
                ", pendingChargesTotalLabel=" + pendingChargesTotalLabel +
                ", clearanceStatusLabel=" + clearanceStatusLabel +
                ", statusLabel=" + statusLabel +
                ", clearanceRemarksField=" + clearanceRemarksField +
                ", confirmClearanceResultButton=" + confirmClearanceResultButton +
                ", backButton=" + backButton +
                '}';
    }
}
