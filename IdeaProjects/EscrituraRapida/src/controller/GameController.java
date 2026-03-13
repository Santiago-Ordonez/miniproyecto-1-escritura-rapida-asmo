package controller;

import javafx.fxml.FXML;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.util.Duration;

import model.game.Game;
import model.words.Words;
import model.time.TimeManager;

import java.util.Random;

public class GameController {
	@FXML private Label levelLabel;
	@FXML private Label timeLabel;
	@FXML private Label wordLabel;
	@FXML private Label resultLabel;
	@FXML private Button verifyButton;
	@FXML private Button restartButton;
	@FXML private TextField entry;
	
	private Game game;
	private Words words;
	private TimeManager timeManager;
	
	private Timeline timeline;
	
	private int timeRemaining;
	private String currentWord;
	
	private final Random random = new Random();
	
	private final String[] congrats = {"Correcto", "Bien hecho", "Perfecto", "Excelente", "Aprobado"};
	
	@FXML
	public void initialize(){
		game = new Game();
		words = new Words();
		timeManager = new TimeManager();
		
		getWord();
		setTime();
		playTimer();
		
		restartButton.setDisable(true);
		resultLabel.setText("");
		
		levelLabel.setText("Nivel: 1");
	}
	
	@FXML
	private void handleVerify(){
		String entered = entry.getText();
		
		if(entered.equals(currentWord)){
			game.nextLevel();
			
			if(game.getLevel() >= words.totalLevels()){
				resultLabel.setText("¡¡GANASTE!!\nErrorres: "+game.getFails());
				
				entry.setDisable(true);
				verifyButton.setDisable(true);
				restartButton.setDisable(false);
				timeline.stop();
			}else{
				levelLabel.setText("Nivel: "+(game.getLevel()+1));
				
				resultLabel.setText(congrats[random.nextInt(congrats.length)]);
				
				setTime();
				entry.clear();
				getWord();
			}
		}else if(entered.equals("")){
			resultLabel.setText("No sé ingresó nada");
			entry.clear();
			game.addFail();
		}else{
			resultLabel.setText("Incorrecto");
			entry.clear();
			game.addFail();
		}
	}
	
	@FXML
	private void handleRestart(){
		entry.clear();
		game.restart();
		timeManager.restart();
		
		getWord();
		resultLabel.setText("");
		
		setTime();
		timeline.play();
		
		verifyButton.setDisable(false);
		entry.setDisable(false);
		restartButton.setDisable(true);
	}
	
	private void getWord(){
		currentWord = words.getWord(game.getLevel());
		
		wordLabel.setText(currentWord);
	}
	
	private void setTime(){
		timeRemaining = timeManager.calculateTime(game.getLevel());
	}
	
	private void playTimer(){
		timeline = new Timeline(
			new KeyFrame(Duration.seconds(1), e ->{
				timeRemaining--;
				
				timeLabel.setText("Tiempo: "+ timeRemaining);
				
				if(timeRemaining <= 0){
					String entered = entry.getText();
					
					if(entered.equals(currentWord)){
						game.nextLevel();
						
						if(game.getLevel() >= words.totalLevels()){
							resultLabel.setText("¡¡GANASTE!!\nErrores: "+game.getFails());
							entry.setDisable(true);
							verifyButton.setDisable(true);
							restartButton.setDisable(false);
							
							timeline.stop();
						}else{
							entry.clear();
							resultLabel.setText(congrats[random.nextInt(congrats.length)]);
							
							setTime();
							getWord();
							
							levelLabel.setText("Nivel: "+(game.getLevel()+1));
						}
					}else{
						game.addFail();
						
						resultLabel.setText("Perdiste\nErrores: "+game.getFails());
						
						timeline.stop();
						
						timeLabel.setText("Se acabó el tiempo");
						
						restartButton.setDisable(false);
						entry.setDisable(true);
						verifyButton.setDisable(true);
					}
				}
			})
		);
		timeline.setCycleCount(Timeline.INDEFINITE);
		timeline.play();
	}
}
