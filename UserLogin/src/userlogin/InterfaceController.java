import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.ResourceBundle;


public class InterfaceController {

    @FXML
    private TextField Username;

    @FXML
    private PasswordField Password;

    @FXML
    private Button Loginbtn;

 public void Loginbtn(ActionEvent event){
     String username = username.getText();
     String Password = password.getText();
 if(Username == "" && password == "" ){
     JoptionPane.showMessageDialog(null ,"Fill all firlds");
 }else{
     Class.forName("com.mysqL.cj.jdbc.Driver");
     Connection con = DiverManage.getConnection("jdbc:mysql://Location:3306/mark","root","");
     System.out.println("Login Successful");
     }
 }
@Override
public void initialize(URL url, ResourceBundle rb){
   }

} 