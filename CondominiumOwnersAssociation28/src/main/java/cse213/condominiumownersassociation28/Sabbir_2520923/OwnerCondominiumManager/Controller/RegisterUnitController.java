package cse213.condominiumownersassociation28.Sabbir_2520923.OwnerCondominiumManager.Controller;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Sabbir_2520923.Model.Unit;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;


public class RegisterUnitController {

    @FXML
    private TextField blockTF;
    @FXML
    private TextField unitNumberTF;
    @FXML
    private TextField floorTF;
    @FXML
    private TextField sizeTF;
    @FXML
    private TextField baseFeeTF;
    @FXML
    private Label messageLabel;
    @FXML
    private TableView<Unit> unitTable;
    @FXML
    private TableColumn<Unit, String> unitIdTC;
    @FXML
    private TableColumn<Unit, String> blockTC;
    @FXML
    private TableColumn<Unit, String> unitNumberTC;
    @FXML
    private TableColumn<Unit, Integer> floorTC;
    @FXML
    private TableColumn<Unit, Double> sizeTC;
    @FXML
    private TableColumn<Unit, Double> baseFeeTC;
    @FXML
    private TableColumn<Unit, String> statusTC;

    private final String UNIT_FILE = "BinFiles/Unit.bin";


    @FXML
    public void initialize() {
        unitIdTC.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        blockTC.setCellValueFactory(new PropertyValueFactory<>("block"));
        unitNumberTC.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        floorTC.setCellValueFactory(new PropertyValueFactory<>("floor"));
        sizeTC.setCellValueFactory(new PropertyValueFactory<>("size"));
        baseFeeTC.setCellValueFactory(new PropertyValueFactory<>("baseFee"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadUnitTable();
    }

    @FXML
    public void registerButtonOnAction(ActionEvent actionEvent) {
        String block = blockTF.getText().trim();
        String unitNumber = unitNumberTF.getText().trim();
        String floorText = floorTF.getText().trim();
        String sizeText = sizeTF.getText().trim();
        String baseFeeText = baseFeeTF.getText().trim();


        if (!block.matches("[A-Za-z0-9]{1,10}")) {
            messageLabel.setText("Block is required.");
            return;
        }
        if (!unitNumber.matches("[A-Za-z0-9-]{1,15}")) {
            messageLabel.setText("Unit Number is required.");
            return;
        }

        int floor;
        try {
            floor = Integer.parseInt(floorText);
        } catch (NumberFormatException e) {
            messageLabel.setText("Floor must be a positive number between 1 and 50.");
            return;
        }
        if (floor < 1 || floor > 50) {
            messageLabel.setText("Floor must be a positive number between 1 and 50.");
            return;
        }

        double size;
        try {
            size = Double.parseDouble(sizeText);
        } catch (NumberFormatException e) {
            messageLabel.setText("Size must be a positive number.");
            return;
        }
        if (size <= 0) {
            messageLabel.setText("Size must be a positive number.");
            return;
        }

        double baseFee;
        try {
            baseFee = Double.parseDouble(baseFeeText);
        } catch (NumberFormatException e) {
            messageLabel.setText("Base Fee must be a positive number.");
            return;
        }
        if (baseFee <= 0) {
            messageLabel.setText("Base Fee must be a positive number.");
            return;
        }


        ArrayList<Unit> unitList = BinaryFileUtil.readList(UNIT_FILE);
        for (Unit unit : unitList) {
            if (unit.getBlock().equalsIgnoreCase(block) && unit.getUnitNumber().equalsIgnoreCase(unitNumber)) {
                messageLabel.setText("Unit " + unitNumber + " in Block " + block + " already exists");
                return;
            }
        }


        String unitId = String.format("UNT-%03d", unitList.size() + 1);
        Unit newUnit = new Unit(unitId, block, unitNumber, floor, size, baseFee, "Vacant", 0.00);
        unitList.add(newUnit);
        BinaryFileUtil.saveList(UNIT_FILE, unitList);


        loadUnitTable();
        clearFields();
        messageLabel.setText("Unit registered successfully");
    }

    @FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        clearFields();
        messageLabel.setText("");
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Sabbir_2520923_View/OwnerCondominiumManagerView/ManagerDashboardView.fxml",
                "Condominium Manager Dashboard");
    }

    private void loadUnitTable() {
        ArrayList<Unit> unitList = BinaryFileUtil.readList(UNIT_FILE);
        unitTable.getItems().clear();
        unitTable.getItems().addAll(unitList);
    }

    private void clearFields() {
        blockTF.clear();
        unitNumberTF.clear();
        floorTF.clear();
        sizeTF.clear();
        baseFeeTF.clear();
    }
}
