package controller;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for managing and playing game audio effects. Preloads sound for efficient reuse and provides playback methods.
 */
public class SoundManager {
    private static final Map<String, MediaPlayer> soundPlayers = new HashMap<>();

    static {
        loadSound("correct", "/resources/sounds/correct.wav");
        loadSound("incorrect", "/resources/sounds/incorrect.wav");
        loadSound("win", "/resources/sounds/win.wav");
        loadSound("lose", "/resources/sounds/lose.wav");
        loadSound("restart", "/resources/sounds/restart.wav");
    }

    private static void loadSound(String key, String path){
        try{
            String fullPath = SoundManager.class.getResource(path).toExternalForm();

            if(fullPath != null){
                Media media = new Media(fullPath);
                MediaPlayer player = new MediaPlayer(media);
                //player.setVolume(0.7);
                soundPlayers.put(key, player);
            }else{
                System.out.println("No se encontró el sonido: " + path);
            }
        }catch(Exception e){
            System.out.println("Error al cargar sonido"+ key+": "+e.getMessage());
        }
    }

    /**
     * Plays the specified sound effect using a preloaded MediaPlayer. Stops and resets if  already playing.
     * @param soundKey the key identifying the sound (e.g., "correct", "win", "lose")
     */
    public static void play(String soundKey){
        MediaPlayer player = soundPlayers.get(soundKey);
        if(player != null) {
            player.stop();
            player.seek(player.getStartTime());
            player.play();
        }
    }
}
