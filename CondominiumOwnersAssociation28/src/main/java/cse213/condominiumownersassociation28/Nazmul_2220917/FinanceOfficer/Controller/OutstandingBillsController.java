package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class OutstandingBillsController {
    @FXML private TableView<?> outstandingBillsTableView;

    @FXML private Label totalOutstandingDuesLabel;
    @FXML private Label selectedOwnerLabel;
    @FXML private Label overdueDetailsLabel;
    @FXML private Label statusLabel;

    @FXML private TextField reminderMessageField;

    @FXML private Button sendReminderButton;
    @FXML private Button backButton;

    public OutstandingBillsController(TableView<?> outstandingBillsTableView, Label totalOutstandingDuesLabel, Label selectedOwnerLabel, Label overdueDetailsLabel, Label statusLabel, TextField reminderMessageField, Button sendReminderButton, Button backButton) {
        this.outstandingBillsTableView = outstandingBillsTableView;
        this.totalOutstandingDuesLabel = totalOutstandingDuesLabel;
        this.selectedOwnerLabel = selectedOwnerLabel;
        this.overdueDetailsLabel = overdueDetailsLabel;
        this.statusLabel = statusLabel;
        this.reminderMessageField = reminderMessageField;
        this.sendReminderButton = sendReminderButton;
        this.backButton = backButton;
    }

    public TableView<?> getOutstandingBillsTableView() {
        return outstandingBillsTableView;
    }

    public void setOutstandingBillsTableView(TableView<?> outstandingBillsTableView) {
        this.outstandingBillsTableView = outstandingBillsTableView;
    }

    public Label getTotalOutstandingDuesLabel() {
        return totalOutstandingDuesLabel;
    }

    public void setTotalOutstandingDuesLabel(Label totalOutstandingDuesLabel) {
        this.totalOutstandingDuesLabel = totalOutstandingDuesLabel;
    }

    public Label getSelectedOwnerLabel() {
        return selectedOwnerLabel;
    }

    public void setSelectedOwnerLabel(Label selectedOwnerLabel) {
        this.selectedOwnerLabel = selectedOwnerLabel;
    }

    public Label getOverdueDetailsLabel() {
        return overdueDetailsLabel;
    }

    public void setOverdueDetailsLabel(Label overdueDetailsLabel) {
        this.overdueDetailsLabel = overdueDetailsLabel;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public TextField getReminderMessageField() {
        return reminderMessageField;
    }

    public void setReminderMessageField(TextField reminderMessageField) {
        this.reminderMessageField = reminderMessageField;
    }

    public Button getSendReminderButton() {
        return sendReminderButton;
    }

    public void setSendReminderButton(Button sendReminderButton) {
        this.sendReminderButton = sendReminderButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    @Override
    public String toString() {
        return "OutstandingBillsController{" +
                "outstandingBillsTableView=" + outstandingBillsTableView +
                ", totalOutstandingDuesLabel=" + totalOutstandingDuesLabel +
                ", selectedOwnerLabel=" + selectedOwnerLabel +
                ", overdueDetailsLabel=" + overdueDetailsLabel +
                ", statusLabel=" + statusLabel +
                ", reminderMessageField=" + reminderMessageField +
                ", sendReminderButton=" + sendReminderButton +
                ", backButton=" + backButton +
                '}';
    }
}
