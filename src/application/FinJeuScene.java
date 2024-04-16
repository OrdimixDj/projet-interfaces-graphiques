package application;

import java.util.Optional;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class FinJeuScene {
	@FXML private BorderPane _root;
	@FXML private Label _annonceGagnantsLabel;
	@FXML private Label _joueurLabel;
	@FXML private Label _ordiLabel;
	@FXML private ImageView _resultatJoueurImageView;
	@FXML private ImageView _resultatOrdiImageView;
	@FXML private ImageView _johnCenaImageView;
	@FXML private Button _rejouerButton;

	@FXML private void initialize() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Main.fxmlPath + "barreOutils.fxml"));
            loader.setController(new BarreOutils());
            VBox barreOutils = loader.load();
            _root.setTop(barreOutils);
        } catch (Exception e) {
            e.printStackTrace();
        }

    	_annonceGagnantsLabel.setFont(new Font(Main.options.getFontSize()));
    	_rejouerButton.setFont(new Font(Main.options.getFontSize()));
    	_joueurLabel.setFont(new Font(Main.options.getFontSize()));
    	_ordiLabel.setFont(new Font(Main.options.getFontSize()));
    	
    	if(Main.jeu.JoueurGagne())
    	{
    		_resultatJoueurImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/trophee.png").toString()));
    		_resultatOrdiImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/teteDeMort.png").toString()));
    		
    		String nbViesRestantesText = "";
    		
    		int nbViesRestantes = (Main.jeu.get_maxPointsGagnants() - Main.jeu.get_pointsOrdi());
    		if (nbViesRestantes == 1)
    			nbViesRestantesText = "1 VIE RESTANTE";
    		else
    			nbViesRestantesText = nbViesRestantes + " VIES RESTANTES";
    		
    		_annonceGagnantsLabel.setText("L'ORDINATEUR EST MORT\nFÉLICITATIONS\nTU REMPORTES LA PARTIE\nAVEC SEULEMENT " + nbViesRestantesText);
    		_rejouerButton.setText("T'AS GAGNÉ, MAIS ÉTAIT-CE DE LA CHANCE OU DU TALENT ?\nPROUVE LE, REFAIS UNE PARTIE !\nCLIQUE ICI POUR REJOUER!!!!");
    		_johnCenaImageView.setImage(new Image(Main.class.getResource("/resources/images/johnCenaMusclor.png").toString()));
    	}
    	else // L'ordinateur gagne
    	{
    		_resultatJoueurImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/teteDeMort.png").toString()));
    		_resultatOrdiImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/trophee.png").toString()));

    		String nbViesRestantesText = "";
    		
    		int nbViesRestantes = (Main.jeu.get_maxPointsGagnants() - Main.jeu.get_pointsJoueur());
    		if (nbViesRestantes == 1)
    			nbViesRestantesText = "1 VIE RESTANTE";
    		else
    			nbViesRestantesText = nbViesRestantes + " VIES RESTANTES";
    		
    		
    		_annonceGagnantsLabel.setText("TU ES MORT\nMES CONDOLÉANCES\nTU PERDS LA PARTIE\nL'ORDINATEUR EST LE GRAND GAGNANT\nAVEC SEULEMENT "
    				+ nbViesRestantesText);
    		_rejouerButton.setText("UNE REVANCHE ?\nJE SAIS PAS TOI, MAIS MOI JE FINIS PAS SUR UNE DÉFAITE\nCLIQUE ICI POUR REJOUER!!!!");
    		_johnCenaImageView.setImage(new Image(Main.class.getResource("/resources/images/johnCenaSeum.png").toString()));
    	}
    	
    	Main.enPartie = false;
        Platform.runLater(_root::requestFocus);
    }
	
	@FXML private void boutonRejouer() {
		try {
			Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
					JeuScene.class), Main.title);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
