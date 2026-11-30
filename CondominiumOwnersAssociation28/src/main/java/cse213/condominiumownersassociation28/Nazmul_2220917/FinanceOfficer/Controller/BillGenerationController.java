package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class BillGenerationController {
    @FXML private ComboBox<String> billingMonthComboBox;
    @FXML private ComboBox<Integer> billingYearComboBox;
    @FXML private DatePicker dueDatePicker;
    @FXML private Label occupiedUnitsLabel;
    @FXML private Label statusLabel;

    @FXML private Button generateMonthlyBillsButton;
    @FXML private Button backButton;

    @FXML private TableView<?> billsTableView;

    public BillGenerationController(ComboBox<String> billingMonthComboBox, ComboBox<Integer> billingYearComboBox, DatePicker dueDatePicker, Label occupiedUnitsLabel, Label statusLabel, Button generateMonthlyBillsButton, Button backButton, TableView<?> billsTableView) {
        this.billingMonthComboBox = billingMonthComboBox;
        this.billingYearComboBox = billingYearComboBox;
        this.dueDatePicker = dueDatePicker;
        this.occupiedUnitsLabel = occupiedUnitsLabel;
        this.statusLabel = statusLabel;
        this.generateMonthlyBillsButton = generateMonthlyBillsButton;
        this.backButton = backButton;
        this.billsTableView = billsTableView;
    }

    public ComboBox<String> getBillingMonthComboBox() {
        return billingMonthComboBox;
    }

    public void setBillingMonthComboBox(ComboBox<String> billingMonthComboBox) {
        this.billingMonthComboBox = billingMonthComboBox;
    }

    public ComboBox<Integer> getBillingYearComboBox() {
        return billingYearComboBox;
    }

    public void setBillingYearComboBox(ComboBox<Integer> billingYearComboBox) {
        this.billingYearComboBox = billingYearComboBox;
    }

    public DatePicker getDueDatePicker() {
        return dueDatePicker;
    }

    public void setDueDatePicker(DatePicker dueDatePicker) {
        this.dueDatePicker = dueDatePicker;
    }

    public Label getOccupiedUnitsLabel() {
        return occupiedUnitsLabel;
    }

    public void setOccupiedUnitsLabel(Label occupiedUnitsLabel) {
        this.occupiedUnitsLabel = occupiedUnitsLabel;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public Button getGenerateMonthlyBillsButton() {
        return generateMonthlyBillsButton;
    }

    public void setGenerateMonthlyBillsButton(Button generateMonthlyBillsButton) {
        this.generateMonthlyBillsButton = generateMonthlyBillsButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    public TableView<?> getBillsTableView() {
        return billsTableView;
    }

    public void setBillsTableView(TableView<?> billsTableView) {
        this.billsTableView = billsTableView;
    }

    @Override
    public String toString() {
        return "BillGenerationController{" +
                "billingMonthComboBox=" + billingMonthComboBox +
                ", billingYearComboBox=" + billingYearComboBox +
                ", dueDatePicker=" + dueDatePicker +
                ", occupiedUnitsLabel=" + occupiedUnitsLabel +
                ", statusLabel=" + statusLabel +
                ", generateMonthlyBillsButton=" + generateMonthlyBillsButton +
                ", backButton=" + backButton +
                ", billsTableView=" + billsTableView +
                '}';
    }
}