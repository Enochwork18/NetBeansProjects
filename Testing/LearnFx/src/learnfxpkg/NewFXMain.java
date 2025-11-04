package learnfxpkg;



import java.io.IOException;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import static javafx.scene.paint.Color.color;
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
 */
public class NewFXMain extends Application {
    
    @Override
    public void start(Stage primaryStage) throws IOException {
        
        
//    Group root = new Group();

    Parent root = FXMLLoader.load (getClass().getResource("firstFXML.fxml"));
    Scene scene = new Scene(root, 400, 300, Color.SILVER);

//    Text texts = new Text();
//    texts.setText("Hello Tribals");
//    texts.setX(100);
//    texts.setY(100);
//    texts.setFont(Font.font("Verdana", FontWeight.THIN, FontPosture.ITALIC, 30 ));
//    texts.setFill(Color.BLUE);
//    texts.setUnderline(true);
//    
//    Text textObj = new Text();
//    textObj.setText("Hello");
//    textObj.setX(200);
//    textObj.setY(200);
//    
//    
//    //Lines For Shape
//    Line line = new Line();
//    line.setStartX(100);
//    line.setStartY(50);
//    line.setEndX(70);
//    line.setEndY(30);
//    
//    Line line2 = new Line( 20, 150, 100, 100);
//    line2.setFill(Color.LAWNGREEN);
//    
//    //Rectanggle
//    Rectangle rect = new Rectangle();
//    rect.setX(300);
//    rect.setY(220);
//    rect.setWidth(150);
//    rect.setHeight(100);
//    rect.setFill(Color.CORAL);
//    rect.setStroke(Color.INDIGO);
//    rect.setStrokeWidth(5);
//    rect.setArcHeight(10);
//    rect.setArcWidth(10);
//    
//    //Circle
//    Circle circle = new Circle();
//    circle.setCenterX(200);
//    circle.setCenterY(400);
//    circle.setRadius(90);
//    circle.setFill(Color.YELLOW);
//    
//    //Triangle
//    Polygon triangle = new Polygon();
//    triangle.getPoints().setAll( 0.0, 0.0, 100.0, 200.0, 200.0, 100.0);
//    triangle.setFill(Color.BLUE);
//    
//
//    //Image
//    Image img = new Image ( getClass().getResourceAsStream("chicken.jpg"));
//    ImageView imgView = new ImageView(img);
//    imgView.setX(200);
//    imgView.setY(400);
//    
//    Image icon = new Image ( getClass().getResourceAsStream("chicken.jpg"));
//
//    
//    root.getChildren().add(texts);
//    root.getChildren().add(textObj);
//    root.getChildren().add(line);
//    root.getChildren().add(line2);
//    root.getChildren().add(rect);
//    root.getChildren().add(circle);
//    root.getChildren().add(triangle);
//    root.getChildren().add(imgView);
//    
//
//    
    primaryStage.setScene(scene);
    primaryStage.show();
    ///////////App Title
//    primaryStage.setTitle("Setting");
    //============ICON
//    primaryStage.getIcons().add(icon);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
