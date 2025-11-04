package controller.dbConnection;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * FXML Controller class
 *
 * @author rifat
 */
public class ConnectToMySqlController implements Initializable {
    @FXML
    private TextField tfHostName;
    @FXML
    private TextField tfPortName;
    @FXML
    private TextField tfUserName;
    @FXML
    private PasswordField pfPassword;
    @FXML
    private Button btnSave;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void btnSaveOnAction(ActionEvent event) {
        try {
            // Input validation (add more if needed)
            if (tfHostName.getText().isEmpty() || tfPortName.getText().isEmpty() || tfUserName.getText().isEmpty()
                    || pfPassword.getText().isEmpty()) {
                showAlert("Error", "All fields must be filled.");
                return;
            }

            // Database connection
            String url = "jdbc:mysql://" + tfHostName.getText() + ":" + tfPortName.getText() + "/";
            String user = tfUserName.getText();
            String password = pfPassword.getText();

            Connection connection = DriverManager.getConnection(url, user, password);

            // Do something with the connection if needed

            // Close the connection when done
            connection.close();

            showAlert("Success", "Connection established successfully!");
        } catch (SQLException e) {
            // Handle database connection errors
            showAlert("Error", "Failed to connect to the database. Check your credentials and try again.");
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
