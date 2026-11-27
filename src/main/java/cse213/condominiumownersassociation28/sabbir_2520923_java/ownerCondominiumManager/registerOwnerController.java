package cse213.condominiumownersassociation28.sabbir_2520923_java.ownerCondominiumManager;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

public class registerOwnerController
{
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TableColumn<String> PhoneNoTC;
    @javafx.fxml.FXML
    private TableColumn<String> nameTC;
    @javafx.fxml.FXML
    private TextField phoneNumberTF;
    @javafx.fxml.FXML
    private TableColumn<Integer> nidTC;
    @javafx.fxml.FXML
    private ComboBox<Integer> vacantUnitTF;
    @javafx.fxml.FXML
    private TableColumn<Integer> vacantUnitTC;
    @javafx.fxml.FXML
    private TextField nidNumberTF;
    @javafx.fxml.FXML
    private TextField emailAddressTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
    }
}