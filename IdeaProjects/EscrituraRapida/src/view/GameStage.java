package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class GameStage {
	public static void start(Stage stage){
		try{
			FXMLLoader loader = new FXMLLoader(GameStage.class.getResource("interface.fxml"));
			Parent root = loader.load();

			Scene scene = new Scene(root);

			stage.setTitle("Escritura Rápida");
			scene.getStylesheets().add(GameStage.class.getResource("/resources/styles.css").toExternalForm());
			stage.getIcons().add(new Image(GameStage.class.getResourceAsStream("/resources/icono.png")));

			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
