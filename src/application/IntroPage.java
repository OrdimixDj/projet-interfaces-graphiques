package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

public class IntroPage {
	@FXML private BorderPane _root;
	@FXML private Button _startButton;
	
	@FXML private void startButtonClicked() {
		try {
			Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
					JeuScene.class), Main.title);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@FXML private void initialize() {
		Main.ajouterBarreDoutils(_root);
        
        _startButton.setFont(new Font(Main.options.getFontSize()));

        Platform.runLater(_root::requestFocus);
    }
}
