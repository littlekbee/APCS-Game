import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Font; 
import javafx.geometry.Pos; 
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.animation.AnimationTimer;
import java.util.Arrays; 


public class Main extends Application {

	public static void main(String[] args) {
		launch();
		
	}
	
	
	@Override
    public void start(Stage stage) {
        VBox screen = new VBox(10); 
        Label title = new Label("");
        
        Scene scene = new Scene(screen, 240, 240);
        
        double[] beats = {};
        String[] arrows = {};
        Arrow[] arrowList = new Arrow[beats.length]; 
        
        for (int i = 0; i < beats.length; i++) {
        	arrowList[i] = new Arrow(arrows[i], beats[i]);
        }
        
        
        screen.getChildren().add(title);
        stage.setScene(scene);
        stage.show();  
	}
}
