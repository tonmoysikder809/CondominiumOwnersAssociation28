package cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class FinancialReportController {
    @FXML private ComboBox<String> monthComboBox;
    @FXML private ComboBox<Integer> yearComboBox;

    @FXML private TextArea reportPreviewArea;
    @FXML private Label statusLabel;

    @FXML private Button generatePreviewButton;
    @FXML private Button saveAsTextFileButton;
    @FXML private Button backButton;

    public FinancialReportController(ComboBox<String> monthComboBox, ComboBox<Integer> yearComboBox, TextArea reportPreviewArea, Label statusLabel, Button generatePreviewButton, Button saveAsTextFileButton, Button backButton) {
        this.monthComboBox = monthComboBox;
        this.yearComboBox = yearComboBox;
        this.reportPreviewArea = reportPreviewArea;
        this.statusLabel = statusLabel;
        this.generatePreviewButton = generatePreviewButton;
        this.saveAsTextFileButton = saveAsTextFileButton;
        this.backButton = backButton;
    }

    public ComboBox<String> getMonthComboBox() {
        return monthComboBox;
    }

    public void setMonthComboBox(ComboBox<String> monthComboBox) {
        this.monthComboBox = monthComboBox;
    }

    public ComboBox<Integer> getYearComboBox() {
        return yearComboBox;
    }

    public void setYearComboBox(ComboBox<Integer> yearComboBox) {
        this.yearComboBox = yearComboBox;
    }

    public TextArea getReportPreviewArea() {
        return reportPreviewArea;
    }

    public void setReportPreviewArea(TextArea reportPreviewArea) {
        this.reportPreviewArea = reportPreviewArea;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    public Button getGeneratePreviewButton() {
        return generatePreviewButton;
    }

    public void setGeneratePreviewButton(Button generatePreviewButton) {
        this.generatePreviewButton = generatePreviewButton;
    }

    public Button getSaveAsTextFileButton() {
        return saveAsTextFileButton;
    }

    public void setSaveAsTextFileButton(Button saveAsTextFileButton) {
        this.saveAsTextFileButton = saveAsTextFileButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setBackButton(Button backButton) {
        this.backButton = backButton;
    }

    @Override
    public String toString() {
        return "FinancialReportController{" +
                "monthComboBox=" + monthComboBox +
                ", yearComboBox=" + yearComboBox +
                ", reportPreviewArea=" + reportPreviewArea +
                ", statusLabel=" + statusLabel +
                ", generatePreviewButton=" + generatePreviewButton +
                ", saveAsTextFileButton=" + saveAsTextFileButton +
                ", backButton=" + backButton +
                '}';
    }
}