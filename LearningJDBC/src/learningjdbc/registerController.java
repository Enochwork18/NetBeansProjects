/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package learningjdbc;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 *
 * @author JOSEPH01
 */
public class registerController {
    
    @FXML
    private Parent root;
    private Scene scene;
    private Stage stage;
    
    @FXML
    private PasswordField confirmField;

    @FXML
    private Label confirmPassword;

    @FXML
    private Label fullname;

    @FXML
    private TextField fullnameField;

    @FXML
    private Hyperlink loginLink;

    @FXML
    private Label password;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button registerButton;

    @FXML
    private Label registerHeader;

    @FXML
    private Label usernameLabel;

    @FXML
    private TextField usernameField;

    @FXML
    public void register(ActionEvent event) throws ClassNotFoundException, SQLException {
            if(usernameField.getText().isEmpty() && passwordField.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "please fill all fields!");
        }else{
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/users", "root", "");
                 JOptionPane.showMessageDialog(null, "User registered successfully");
                 String username = usernameField.getText();
                 String passkey = passwordField.getText();
                 
                 // sql query
                String insertQuery = "INSERT INTO details (username, passkey) VALUES (?, ?)";
                  //heree
                 PreparedStatement ps = conn.prepareStatement( insertQuery );
                    ps.setString(1, username);
                    ps.setString(2, passkey);
                // Execute the INSERT statement
                int rowsAffected = ps.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "User registered successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to register user");
                }
                 //end heree
                 // end sql query
            }catch(ClassNotFoundException err){
                System.out.println(err);
            }
            
        }
    }
    
    /**
     *
     * @param event
     * @throws java.io.IOException
     */
    public void loginScene(ActionEvent event) throws IOException {
        FXMLLoader newLoad = new FXMLLoader(getClass().getResource("login.fxml"));
         //newLoad will load the second scene
        root = newLoad.load();
        loginController login  = newLoad.getController();
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
