package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class JeuScene {
	@FXML private BorderPane _root;
	@FXML private Label _joueurLabel;
	@FXML private Label _ordiLabel;
	@FXML private Label _instructionsLabel;
	private int viesRestantes = Main.nbVies;
	
	@FXML private void initialize() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Main.fxmlPath + "barreOutils.fxml"));
            loader.setController(new BarreOutils());
            VBox barreOutils = loader.load();

            _root.setTop(barreOutils);
        } catch (Exception e) {
            e.printStackTrace();
        }
        

    	_joueurLabel.setFont(new Font(Main.fontSize * Main.fontCoef));
    	_ordiLabel.setFont(new Font(Main.fontSize * Main.fontCoef));
    	_instructionsLabel.setFont(new Font(Main.fontSize * Main.fontCoef));
    	
        Platform.runLater(_root::requestFocus);
    }
}
