package cse213.condominiumownersassociation28.sabbir_2520923_java;

import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class loginController
{

    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private PasswordField passwordPF;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TextField idTF;
    @javafx.fxml.FXML
    private TextField statusTF;
    @javafx.fxml.FXML
    private TextField roleTF;

    @javafx.fxml.FXML
    public void loginButtonOnAction(ActionEvent actionEvent) {
        int id = Integer.parseInt(idTF.getText());
            String password = passwordPF.getText();

        if (idTF.getText().length() == 4)
            File f = new File("OwnerConminimumManager.bin");
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);


                while(true){
                    try{
                        OwnerConminimumManager a = (OwnerConminimumManager) ois.readObject()
                        if (a.getId()== userId && a.getPassword().equal(password))  {
                            //scene switch
                            return;
                        }
                    }
                    catch (Exception e1){
                        errorMessageLabel.setText("ID & Password did not match");
                        break;
                    }
                }
            }

            catch (Exception e){
                e.printStackTrace();

            }
        }
        else{
            File f = new File ("UnitOwner.bin")
    }
}