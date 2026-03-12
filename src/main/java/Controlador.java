package main.java;

import javafx.fxml.FXML;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.util.Duration;

import java.util.Random;

public class Controlador {
    @FXML private Label levelLabel;
    @FXML private Label timeLabel;
    @FXML private Label wordLabel;
    @FXML private Label resultLabel;
    @FXML private Button verifyButton;
    @FXML private Button restartButton;
    @FXML private TextField entry;

    private final String[][] levels = {
            {"hola mundo", "java básico", "modo historia", "sol"},
            {"programación estructurada", "clase abstracta", "bucle infinito", "luz"},
            {"estructura de datos", "memoria dinámica", "variable global", "mar"},
            {"sistema operativo", "compilador moderno", "herencia simple", "red"},
            {"vida", "código", "java", "loop"},
            {"interfaz gráfica", "evento del botón", "tiempo límite", "nube"},
            {"máquina virtual", "compilar proyecto", "entrada estándar", "git"},
            {"programación orientada a objetos", "nivel avanzado", "control de flujo", "cpu"},
            {"desarrollo backend", "diseño modular", "arquitectura limpia", "ram"},
            {"debug", "array", "null", "byte"},
            {"clase final", "método estático", "atributo privado", "redes"},
            {"algoritmo eficiente", "estructura jerárquica", "modelo entidad relación", "datos"},
            {"lógica booleana", "expresión lambda", "colección dinámica", "linux"},
            {"compresión de datos", "inteligencia artificial", "máquina de estados", "proxy"},
            {"if", "for", "while", "switch"},
            {"patrón de diseño", "arquitectura cliente servidor", "base de datos relacional", "cloud"},
            {"memoria heap", "programa concurrente", "hilo secundario", "hash"},
            {"proceso en ejecución", "entrada del usuario", "salida estándar", "json"},
            {"estructura repetitiva", "condición verdadera", "bloque try catch", "html"},
            {"web", "api", "sql", "xml"},
            {"motor gráfico", "simulación virtual", "renderizado rápido", "pixel"},
            {"modelo tridimensional", "animación fluida", "colisión simple", "frame"},
            {"optimización avanzada", "respuesta inmediata", "interacción usuario", "cache"},
            {"sistema distribuido", "sincronización precisa", "memoria compartida", "nodo"},
            {"bit", "log", "key", "map"},
            {"desarrollo móvil", "aplicación híbrida", "control de versiones", "repo"},
            {"arquitectura limpia", "inyección de dependencias", "principio sólido", "class"},
            {"ciclo de vida", "interfaz funcional", "estructura modular", "thread"},
            {"procesamiento paralelo", "computación en la nube", "modelo reactivo", "stack"},
            {"int", "var", "let", "run"},
            {"entorno virtual", "programación funcional", "gestión de memoria", "queue"},
            {"patrón observador", "modelo vista controlador", "expresión regular", "event"},
            {"estructura abstracta", "optimización dinámica", "proceso asíncrono", "token"},
            {"compilación cruzada", "arquitectura escalable", "seguridad básica", "port"},
            {"git", "bug", "jar", "sdk"},
            {"java", "node", "rust", "dart"},
            {"loop", "byte", "void", "enum"},
            {"hash", "heap", "json", "yaml"},
            {"code", "task", "sync", "core"},
            {"data", "flow", "test", "mock"},
            {"run", "build", "push", "pull"},
            {"fast", "slow", "hard", "soft"},
            {"true", "false", "null", "init"},
            {"play", "game", "win", "fail"},
            {"end", "max", "min", "try"}
    };
    private final String[] congrats = {"Correcto!", "Bien hecho", "Perfecto", "Excelente", "Aprobado"};

    private final Random random = new Random();
    private Timeline timeline;
    private int time_remaining;
    private int time_level = 22;
    private int level = 0;
    private int fails = 0;
    private String current_word;
    private String word_entered;

    @FXML
    public void initialize(){
        getWord();
        setTime();
        playTimer();
        restartButton.setDisable(true);
        resultLabel.setText("");
        levelLabel.setText("Nivel: 1");

        verifyButton.setOnMouseEntered(e -> {
            verifyButton.setStyle(
                    "-fx-background-color: rgba(255, 75, 92, 1);"+
                    "-fx-text-fill: white;"+
                    "-fx-font-size: 18px;"+
                    "-fx-background-radius: 12;"
            );
        });

        verifyButton.setOnMouseExited(e ->{
            verifyButton.setStyle(
                    "-fx-background-color: rgba(255, 75, 92, 0.75);"+
                    "-fx-text-fill: white;"+
                    "-fx-font-size: 16px;"+
                    "-fx-background-radius: 12;"
            );
        });

        restartButton.setOnMouseEntered(e -> {
            restartButton.setStyle(
                    "-fx-background-color: #D6ACEB;"+
                    "-fx-text-fill: white;"+
                    "-fx-font-size: 18px;"+
                    "-fx-background-radius: 12;"
            );
        });

        restartButton.setOnMouseExited(e ->{
            restartButton.setStyle(
                    "-fx-background-color: #B28AEA;"+
                    "-fx-text-fill: white;"+
                    "-fx-font-size: 16px;"+
                    "-fx-background-radius: 12;"
            );
        });
    }

    @FXML
    private void handleVerify(){
        word_entered = entry.getText();
        if (word_entered.equals(current_word)) {
            level++;
            if(level >= levels.length){
                resultLabel.setText("GANASTE!!!\nErrores: " + fails);
                entry.setDisable(true);
                verifyButton.setDisable(true);
                restartButton.setDisable(false);
                timeline.stop();
            }else {
                levelLabel.setText("Nivel: " + (level + 1));
                resultLabel.setText(congrats[random.nextInt(congrats.length)]);
                setTime();
                entry.clear();
                getWord();
            }
        } else if (word_entered.equals("")) {
            resultLabel.setText("No se ingresó nada");
            fails++;
        } else {
            resultLabel.setText("Incorrecto!");
            fails++;
        }
    }
    @FXML
    private void handleRestart(){
        entry.clear();
        level = 0;
        time_level = 22;
        fails = 0;
        getWord();
        resultLabel.setText("");
        setTime();
        timeline.play();
        verifyButton.setDisable(false);
        entry.setDisable(false);
        restartButton.setDisable(true);
    }

    private void getWord(){
        current_word = levels[level][random.nextInt(levels[level].length)];
        wordLabel.setText(current_word);
    }

    private void setTime(){
        if(level % 5 == 0){
            time_level -= 2;
            if(time_level < 2){
                time_level = 2;
            }
        }
        time_remaining = time_level;
    }

    private void playTimer(){
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e->{
                    time_remaining--;
                    timeLabel.setText("Tiempo: " + time_remaining);

                    if(time_remaining <= 0){
                        word_entered = entry.getText();
                    	if(word_entered.equals(current_word)){
                    	    level++;
                            if(level >= levels.length){
                                resultLabel.setText("GANASTE!!!\nErrores: " + fails);
                                entry.setDisable(true);
                                verifyButton.setDisable(true);
                                restartButton.setDisable(false);
                                timeline.stop();
                            }else {
                                entry.clear();
                                resultLabel.setText(congrats[random.nextInt(congrats.length)]);
                                setTime();
                                getWord();
                                levelLabel.setText("Nivel: " + (level + 1));
                            }
                    	}else{
                            fails++;
                    	    resultLabel.setText("Perdiste\nErrores: " + fails);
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
