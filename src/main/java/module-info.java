module cse213.condominiumownersassociation28 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens cse213.condominiumownersassociation28 to javafx.fxml;
    exports cse213.condominiumownersassociation28;

    // User-1 and User-2 (Sabbir)
    opens cse213.condominiumownersassociation28.sabbir_2520923_java.ownerCondominiumManager to javafx.fxml;
    opens cse213.condominiumownersassociation28.sabbir_2520923_java.unitOwner to javafx.fxml;
    opens cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.nonUser to javafx.base;
    opens cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.user to javafx.base;
    // needed so the User Accounts table can read getUserId(), getUsername(), ... of the shared User class
    opens cse213.condominiumownersassociation28.Shared to javafx.base;
}
