module cse213.condominiumownersassociation28 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens cse213.condominiumownersassociation28 to javafx.fxml;
    exports cse213.condominiumownersassociation28;

    opens cse213.condominiumownersassociation28.Login.Controller to javafx.fxml;
    opens cse213.condominiumownersassociation28.Tonmoy_2311978.FacilityManager.Controller to javafx.fxml;
    opens cse213.condominiumownersassociation28.Tonmoy_2311978.Receptionist.Controller to javafx.fxml;
    opens cse213.condominiumownersassociation28.Sabbir_2520923.OwnerCondominiumManager.Controller to javafx.fxml;
    opens cse213.condominiumownersassociation28.Sabbir_2520923.UnitOwner.Controller to javafx.fxml;
    opens cse213.condominiumownersassociation28.Nazmul_2220917.FinanceOfficer.Controller to javafx.fxml;

    opens cse213.condominiumownersassociation28.Tonmoy_2311978.Model to javafx.base;
    opens cse213.condominiumownersassociation28.Sabbir_2520923.Model to javafx.base;
    opens cse213.condominiumownersassociation28.Shared to javafx.base;
}
