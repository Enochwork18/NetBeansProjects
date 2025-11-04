/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package learningjdbc;


import java.io.IOException;
import java.sql. *;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 *
 * @author JOSEPH01
 */
public class loginController {
    
    @FXML
    private Parent root;
    private Scene scene;
    private Stage stage;
    
    @FXML
    private Button loginButton;
    
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label password;
    @FXML
    private Label username;
    @FXML
    private Label errorMessage;
    
    public void login(ActionEvent e) throws ClassNotFoundException, SQLException{
        if(usernameField.getText().isEmpty() && passwordField.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "please fill all fields!");
            errorMessage.setText("make sure you fill each fields.");
        }else{
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/users", "root", "");
                 String user = usernameField.getText();
                 JOptionPane.showMessageDialog(null, "Welcome, "+user);
                 //heree
//                 PreparedStatement ps = conn.prepareStatement( "Select * from details where username = ? and passkey = ?" );
//                    ps.setString(1, "jide");
//                    ps.setString(2, "joseph0x");
//                ResultSet rs = (ResultSet)ps.executeQuery();
//
//                if(rs.next()){
//                    JOptionPane.showMessageDialog(null, "details found");
//                }else{
//                    JOptionPane.showMessageDialog(null, "incorrect details");
//                }
                 //end heree
            }catch(ClassNotFoundException err){
                System.out.println(err);
            }
            
        }
    }
        public void registerScene(ActionEvent event) throws IOException {
        FXMLLoader newLoad = new FXMLLoader(getClass().getResource("register.fxml"));
         //newLoad will load the second scene
        root = newLoad.load();
        registerController login  = newLoad.getController();
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
