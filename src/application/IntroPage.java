package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class IntroPage {
	@FXML private BorderPane _root;
	
	@FXML private void startButtonClicked() {
		try {
			Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
					JeuScene.class), "Pierre Feuille Ciseaux");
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
        Platform.runLater(_root::requestFocus);
    }
}
