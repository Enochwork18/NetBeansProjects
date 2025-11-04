/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package scene1;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;



/**
 *
 * @author Bismark Enoch
 */
public class Scene1 extends Application {
    
    @Override
    public void start(Stage primaryStage) throw IOException {
             
        Parent root = FXMLpader.load(getClass().getClass().getResource("scene2.fxml"));
        Scene scene = new Scene(root, Color.SILVER);
        Scene.getStylesheets().add(getClass().getResource("css.css").toExternalForm());
        
     
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
