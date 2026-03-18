package main;

import javafx.application.Application;
import javafx.stage.Stage;
import view.GameStage;

/**
 * entry point for the JavaFX application, extending Application to launch thegames stage.
 */
public class Main extends Application{
	/**
	 * Overrides the start method tocall GameStage.start and display the game window.
	 *
	 * @param stage the primary stage provided by JavaFX
	 */
	@Override
	public void start(Stage stage){
		GameStage.start(stage);
	}

	/**
	 * main.Main method to launch the javaFX  application.
	 *
	 * @param args command-line arguments
	 */
	public static void main(String[] args){
		launch();
	}
}
