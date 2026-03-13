package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GameStage {
	public static void start(Stage stage){
		try{
			FXMLLoader loader = new FXMLLoader(
					GameStage.class.getResource("interface.fxml")
			);

			Parent root = loader.load();

			Scene scene = new Scene(root);
			
			stage.setTitle("Escritura Rápida");
			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
