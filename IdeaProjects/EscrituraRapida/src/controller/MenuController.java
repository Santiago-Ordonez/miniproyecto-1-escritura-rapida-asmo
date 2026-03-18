package controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

import java.net.URL;

/**
 * Controller for the initial menu UI, handing the start game button and transition to the main game scene.
 */
public class MenuController {
    /**
     * Handles the start game action, loading and switching to the main game scene.
     * @param event utility used to get the main game scene
     */
    public void startGame(ActionEvent event){
        try{
            URL url = MenuController.class.getResource("/view/interface.fxml");
            URL css = getClass().getResource("/resources/styles.css");

            System.out.println("URL: "+url);
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();

            Scene scene = new Scene(root);

            scene.getStylesheets().add(css.toExternalForm());

            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
