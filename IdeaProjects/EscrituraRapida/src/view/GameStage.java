package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * Manages the main game window, loading the FXML interface, setting up the scene, and configuring stage properties like title, icon, and rezizability.
 */
public class GameStage {
	/**
	 * Initializes and displays the game stage by loading the FXML, creating the scene, applying stylesheets, and showing the stage.
	 *
	 * @param stage the primary stage for the JavaFX application
	 */
	public static void start(Stage stage){
		try{
			FXMLLoader loader = new FXMLLoader(GameStage.class.getResource("menu.fxml"));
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
