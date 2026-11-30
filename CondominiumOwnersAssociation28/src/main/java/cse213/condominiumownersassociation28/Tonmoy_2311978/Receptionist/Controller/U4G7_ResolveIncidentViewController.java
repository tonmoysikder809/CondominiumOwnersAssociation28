package cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller;

import cse213.condominiumownersassociation28.Tonmoy_2311978.Model.SecurityIncident;
import cse213.condominiumownersassociation28.Utility.SceneSwitcher;
import cse213.condominiumownersassociation28.Utility.SessionManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;

public class U4G7_ResolveIncidentViewController
{
    @javafx.fxml.FXML
    private TextArea actionTakenTextArea;
    @javafx.fxml.FXML
    private TableColumn<SecurityIncident, String> incidentIdTableCol;
    @javafx.fxml.FXML
    private TableColumn<SecurityIncident, LocalTime> timeTableCol;
    @javafx.fxml.FXML
    private TableColumn<SecurityIncident, String> unitTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> incidentIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<SecurityIncident, String> locationTableCol;
    @javafx.fxml.FXML
    private TableColumn<SecurityIncident, String> incidentTypeTableCol;
    @javafx.fxml.FXML
    private TableColumn<SecurityIncident, LocalDate> dateTableCol;
    @javafx.fxml.FXML
    private TableColumn<SecurityIncident, String> statusTableCol;
    @javafx.fxml.FXML
    private TableView<SecurityIncident> openSecurityIncidentsTableView;

    @javafx.fxml.FXML
    public void initialize() {
        incidentIdTableCol.setCellValueFactory(new PropertyValueFactory<>("incidentId"));
        dateTableCol.setCellValueFactory(new PropertyValueFactory<>("incidentDate"));
        timeTableCol.setCellValueFactory(new PropertyValueFactory<>("incidentTime"));
        locationTableCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        incidentTypeTableCol.setCellValueFactory(new PropertyValueFactory<>("incidentType"));
        unitTableCol.setCellValueFactory(new PropertyValueFactory<>("unitId"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadOpenIncidents();
    }

    private void loadOpenIncidents() {
        ArrayList<SecurityIncident> incidents = BinaryFileUtil.readList("BinFiles/SecurityIncident.bin");
        openSecurityIncidentsTableView.getItems().clear();
        incidentIdComboBox.getItems().clear();
        for (SecurityIncident s : incidents) {
            if (s.getStatus().equals("Open")) {
                openSecurityIncidentsTableView.getItems().add(s);
                incidentIdComboBox.getItems().add(s.getIncidentId());
            }
        }
    }

    @javafx.fxml.FXML
    public void ruleViolationButtonOnAction(ActionEvent actionEvent) {
        ArrayList<SecurityIncident> incidents = BinaryFileUtil.readList("BinFiles/SecurityIncident.bin");
        for (SecurityIncident s : incidents) {
            if (s.getIncidentId().equals(incidentIdComboBox.getValue())) {
                s.reportRuleViolation(actionTakenTextArea.getText(), SessionManager.getCurrentUser().getUserId(), LocalDate.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/SecurityIncident.bin", incidents);

        new Alert(Alert.AlertType.INFORMATION, "Incident reported as rule violation").showAndWait();
        loadOpenIncidents();
    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent,
                "/cse213/condominiumownersassociation28/Tonmoy_2311978_View/ReceptionistView/ReceptionistDashboardView.fxml",
                "Receptionist Dashboard");
    }

    @javafx.fxml.FXML
    public void closeIncidentButtonOnAction(ActionEvent actionEvent) {
        ArrayList<SecurityIncident> incidents = BinaryFileUtil.readList("BinFiles/SecurityIncident.bin");
        for (SecurityIncident s : incidents) {
            if (s.getIncidentId().equals(incidentIdComboBox.getValue())) {
                s.resolve(actionTakenTextArea.getText(), SessionManager.getCurrentUser().getUserId(), LocalDate.now());
            }
        }
        BinaryFileUtil.saveList("BinFiles/SecurityIncident.bin", incidents);

        new Alert(Alert.AlertType.INFORMATION, "Incident closed").showAndWait();
        loadOpenIncidents();
    }
}
