package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class IntroPage {
	@FXML private BorderPane _root;
	@FXML private Button _startButton;
	
	@FXML private void startButtonClicked() {
		try {
			Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
					JeuScene.class), Main.title);
			Main.enPartie = true;
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@FXML private void initialize() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Main.fxmlPath + "barreOutils.fxml"));
            loader.setController(new BarreOutils());
            VBox barreOutils = loader.load();
            _root.setTop(barreOutils);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        _startButton.setFont(new Font(Main.fontSize*Main.fontCoef));
                
        Platform.runLater(_root::requestFocus);
    }
}
