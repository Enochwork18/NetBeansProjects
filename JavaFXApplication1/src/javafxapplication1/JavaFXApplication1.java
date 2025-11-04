/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package javafxapplication1;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 *
 * @author Bismark Enoch
 */
public class JavaFXApplication1 extends Application {
    
    @Override
    public void start(Stage primaryStage) {
      Group root = new Group();
      primaryStage.setTitle("BOMBOCLAT!");
      Scene scene = new Scene( root, 500, 500, Color.PINK);
      Text text = new Text();
      text.setText("Za WARUDO!");
      text.setX(100);
      text.setY(100);
      text.setFont(Font.font("Times New Roman",FontWeight.BOLD,FontPosture.ITALIC,30));
      text.setFill(Color.CORNSILK);
      text.setUnderline(true);
      
      Text text2 = new Text();
      text.setText("This is Za WARUDO!");
      text.setX(100);
      text.setY(100);
      text.setFont(Font.font("Verdana",FontWeight.BOLD,FontPosture.ITALIC,30));
      text.setFill(Color.CORNSILK);
      text.setUnderline(true);
      
      Line line = new Line();
      line.setStartX(20);
      line.setEndX(10);
      line.setStartY(0);
      line.setEndY(100);
      
      Line line2 = new Line(50, 300, 50, 500);
      line2.setStroke(Color.GOLD);
      
//      creating Rectangle
    Rectangle rect = new Rectangle();
    rect.setX(20);
    rect.setY(150);
    rect.setWidth(100);
    rect.setHeight(100);
    rect.setFill(Color.GREEN);
    rect.setArcHeight(15);
    rect.setArcWidth(20);
    
//    creating circle
    Circle circle = new Circle();
    circle.setCenterX(300);
    circle.setCenterY(200);
    circle.setRadius(50);
    circle.setFill(Color.BLACK);
    
//    creating polygon
    Polygon triangle = new Polygon();
    triangle.getPoints().setAll(0.0, 0.0, 100.0, 200.0, 200.0, 100.0);
    triangle.setFill(Color.BEIGE); 
    
//    Images
    Image img = new Image ("demo.jpg");
    ImageView imgView = new ImageView( img );
    imgView.setX(200); 
    imgView.setY(300);
    
    primaryStage.getIcons().add( img );
      
        root.getChildren().add(text);
        root.getChildren().add(text2);
        root.getChildren().add(line);
        root.getChildren().add(line2);
        root.getChildren().add(rect);
        root.getChildren().add(circle);
        root.getChildren().add(triangle);
        root.getChildren().add(imgView);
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
