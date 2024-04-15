package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class FinJeuScene {
	@FXML private BorderPane _root;
	@FXML private Label _annonceGagnantsLabel;
	@FXML private Label _joueurLabel;
	@FXML private Label _ordiLabel;
	@FXML private HBox _viesJoueurLigne1HBox;
	@FXML private HBox _viesJoueurLigne2HBox;
	@FXML private HBox _viesOrdiLigne1HBox;
	@FXML private HBox _viesOrdiLigne2HBox;
	@FXML private ImageView _resultatJoueurImageView;
	@FXML private ImageView _resultatOrdiImageView;
	@FXML private ImageView _johnCenaImageView;
	GestionJeu jeu;

	public FinJeuScene(GestionJeu jeu) {
		this.jeu = jeu;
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

    	_joueurLabel.setFont(new Font(Main.fontSize * Main.fontCoef));
    	_ordiLabel.setFont(new Font(Main.fontSize * Main.fontCoef));
    	_annonceGagnantsLabel.setFont(new Font(Main.fontSize * Main.fontCoef));
		
    	if(jeu.JoueurGagne()) {
    		_viesOrdiLigne1HBox.setVisible(false);
    		_viesOrdiLigne2HBox.setVisible(false);
    		for(int i = 10; i > Main.nbVies - jeu.get_pointsOrdi(); i--)
    		{
    			for (Node image : _viesJoueurLigne1HBox.getChildren()) {
    	            if(image.getId().equals("_vie" + i + "Joueur"))
    	            {
    	            	image.setVisible(false);
    	            }
    	        }
    			
    			for (Node image : _viesJoueurLigne2HBox.getChildren()) {
    	            if(image.getId().equals("_vie" + i + "Joueur"))
    	            {
    	            	image.setVisible(false);
    	            }
    	        }
    		}	
    	}
    	else
    	{
    		_viesJoueurLigne1HBox.setVisible(false);
    		_viesJoueurLigne2HBox.setVisible(false);
    		
    		for(int i = 10; i > Main.nbVies - jeu.get_pointsJoueur(); i--)
    		{
    			for (Node image : _viesOrdiLigne1HBox.getChildren()) {
    	            if(image.getId().equals("_vie" + i + "Ordi"))
    	            {
    	            	image.setVisible(false);
    	            }
    	        }
    			
    			for (Node image : _viesOrdiLigne2HBox.getChildren()) {
    	            if(image.getId().equals("_vie" + i + "Ordi"))
    	            {
    	            	image.setVisible(false);
    	            }
    	        }
    		}	
    	}
    	
    	Main.enPartie = false;
        Platform.runLater(_root::requestFocus);
    }
}
