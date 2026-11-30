package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class LateFeeController {
    @FXML private TableView<?> overdueBillsTableView;

    @FXML private Label lateFeeRateLabel;
    @FXML private Label calculatedLateFeeLabel;
    @FXML private Label updatedTotalAmountLabel;
    @FXML private Label statusLabel;

    @FXML private Button applyLateFeeButton;
    @FXML private Button backButton;

    public LateFeeController(TableView<?> overdueBillsTableView, Label lateFeeRateLabel, Label calculatedLateFeeLabel, Label updatedTotalAmountLabel, Label statusLabel, Button applyLateFeeButton, Button backButton) {
        this.overdueBillsTableView = overdueBillsTableView;
        this.lateFeeRateLabel = lateFeeRateLabel;
        this.calculatedLateFeeLabel = calculatedLateFeeLabel;
        this.updatedTotalAmountLabel = updatedTotalAmountLabel;
        this.statusLabel = statusLabel;
        this.applyLateFeeButton = applyLateFeeButton;
        this.backButton = backButton;
    }

    public TableView<?> getOverdueBillsTableView() {
        return overdueBillsTableView;
    }

    public void setOverdueBillsTableView(TableView<?> overdueBillsTableView) {
        this.overdueBillsTableView = overdueBillsTableView;
    }

    public Label getLateFeeRateLabel() {
        return lateFeeRateLabel;
    }

    public void setLateFeeRateLabel(Label lateFeeRateLabel) {
        this.lateFeeRateLabel = lateFeeRateLabel;
    }

    public Label getCalculatedLateFeeLabel() {
        return calculatedLateFeeLabel;
    }

    public void setCalculatedLateFeeLabel(Label calculatedLateFeeLabel) {
        this.calculatedLateFeeLabel = calculatedLateFeeLabel;
    }

    public Label getUpdatedTotalAmountLabel() {
        return updatedTotalAmountLabel;
    }

    public void setUpdatedTotalAmountLabel(Label updatedTotalAmountLabel) {
        this.updatedTotalAmountLabel = updatedTotalAmountLabel;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public Button getApplyLateFeeButton() {
        return applyLateFeeButton;
    }

    public void setApplyLateFeeButton(Button applyLateFeeButton) {
        this.applyLateFeeButton = applyLateFeeButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    @Override
    public String toString() {
        return "LateFeeController{" +
                "overdueBillsTableView=" + overdueBillsTableView +
                ", lateFeeRateLabel=" + lateFeeRateLabel +
                ", calculatedLateFeeLabel=" + calculatedLateFeeLabel +
                ", updatedTotalAmountLabel=" + updatedTotalAmountLabel +
                ", statusLabel=" + statusLabel +
                ", applyLateFeeButton=" + applyLateFeeButton +
                ", backButton=" + backButton +
                '}';
    }
}
