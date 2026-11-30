module cse213.condominiumownersassociation28 {
    requires javafx.controls;
    requires javafx.fxml;

    opens cse213.condominiumownersassociation28 to javafx.fxml;
    exports cse213.condominiumownersassociation28;

    opens cse213.condominiumownersassociation28.Login.Controller to javafx.fxml;
    opens cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller to javafx.fxml;
    opens cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller to javafx.fxml;

    opens cse213.condominiumownersassociation28.Tonmoy_2311978.Model to javafx.base;
}
