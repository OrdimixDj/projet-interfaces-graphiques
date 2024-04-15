package application;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class JeuScene {
	@FXML private BorderPane _root;
	@FXML private Label _joueurLabel;
	@FXML private Label _ordiLabel;
	@FXML private Label _instructionsLabel;
	@FXML private HBox _viesJoueurLigne1HBox;
	@FXML private HBox _viesJoueurLigne2HBox;
	@FXML private HBox _viesOrdiLigne1HBox;
	@FXML private HBox _viesOrdiLigne2HBox;
	@FXML private ImageView _choixJoueurImageView;
	@FXML private ImageView _choixOrdiImageView;
	@FXML private ImageView _eclairDeZeus;
	
	@FXML private void choixJoueurClicked(ActionEvent e) {
		if(!Main.enPartie) {
			_eclairDeZeus.setVisible(true);
			_instructionsLabel.setPadding(new Insets(0,40,0,0));
			Main.enPartie = true;
			Main.jeu.Init();
		}
		
		String bId = ((Button)e.getSource()).getId();

		switch (bId) {
			case "_pierreButton":
				Main.jeu.set_nombreJoueur(2);
				_choixJoueurImageView.setImage(new Image(Main.class
		        		.getResource("/resources/images/pierre.png").toString()));
				break;
				
			case "_feuilleButton":
				Main.jeu.set_nombreJoueur(1);
				_choixJoueurImageView.setImage(new Image(Main.class
		        		.getResource("/resources/images/feuille.png").toString()));
				break;
				
			case "_ciseauxButton":
				Main.jeu.set_nombreJoueur(0);
				_choixJoueurImageView.setImage(new Image(Main.class
		        		.getResource("/resources/images/ciseaux.png").toString()));
				break;
		}
		
		Main.jeu.ChoixOrdinateur();
		
		switch (Main.jeu.get_nombreOrdi()) {
		case 0: // ciseaux
			_choixOrdiImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/ciseaux.png").toString()));
			break;
			
		case 1: // feuille
			_choixOrdiImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/feuille.png").toString()));
			break;
			
		case 2: // pierre
			_choixOrdiImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/pierre.png").toString()));
			break;
		}

		//retourne -1 si l'ordinateur gagne la manche
		//          0 si égalité
		//          1 si le joueur gagne la manche
		int resultManche = Main.jeu.CalculerPoints();
		modifierAffichageCoeurs(resultManche);
		modifierAffichageInstructions(resultManche);
		
		if(Main.jeu.Gagnant()) {
			FXMLLoader fxmlLoader = null;
	        try {
	            fxmlLoader = new FXMLLoader(Main.class.getResource(Main.fxmlPath + "finJeuScene.fxml"));
	            fxmlLoader.setController(new FinJeuScene());
	            
		        Main.modifyPrimaryStage(new Scene(fxmlLoader.load()), Main.title);
	        } catch (Exception ev) {
	            System.err.println("Error during FXML load");
	            ev.printStackTrace();
	        }
		}
	}
		
	// -1 si l'ordinateur gagne la manche, 1 si le joueur gagne la manche, 0 si égalité
	private void modifierAffichageCoeurs(int gagnantManche) {
		String perdant = ""; int numCoeur = -1;
		if (gagnantManche == -1) {
			perdant = "Joueur";
			numCoeur = Main.jeu.get_maxPointsGagnants() - Main.jeu.get_pointsOrdi() + 1;
						
			for (Node image : _viesJoueurLigne1HBox.getChildren()) {
	            if(image.getId().equals("_vie" + numCoeur + perdant))
	            {
	            	image.setVisible(false);
	            }
	        }
			
			for (Node image : _viesJoueurLigne2HBox.getChildren()) {
	            if(image.getId().equals("_vie" + numCoeur + perdant))
	            {
	            	image.setVisible(false);
	            }
	        }
		}
		else if (gagnantManche == 1) {
			perdant = "Ordi";
			numCoeur = Main.jeu.get_maxPointsGagnants() - Main.jeu.get_pointsJoueur() + 1;
			
			for (Node image : _viesOrdiLigne1HBox.getChildren()) {
	            if(image.getId().equals("_vie" + numCoeur + perdant))
	            {
	            	image.setVisible(false);
	            }
	        }
			
			for (Node image : _viesOrdiLigne2HBox.getChildren()) {
	            if(image.getId().equals("_vie" + numCoeur + perdant))
	            {
	            	image.setVisible(false);
	            }
	        }
		}
	}
	
	// -1 si l'ordinateur gagne la manche, 1 si le joueur gagne la manche, 0 si égalité
	private void modifierAffichageInstructions(int resultManche) {
		if(resultManche == 0)
		{
			_instructionsLabel.setText("Egalité\nPersonne ne perd\nde vie");
		}
		else
		{
			String texteFinManche = "";
			switch (Main.jeu.get_nombreJoueur() + Main.jeu.get_nombreOrdi()) {
				case 1: // ciseaux contre feuille
					texteFinManche = "Les ciseaux\ndécoupent la feuille\n";
					break;
					
				case 2: // ciseaux contre pierre
					texteFinManche = "La pierre\nécrase les ciseaux\n";
					break;
				case 3: // feuille contre pierre
					texteFinManche = "La feuille\nenveloppe la pierre\n";
					break;
			}
			
			if (resultManche == -1)
			{
				_instructionsLabel.setText(texteFinManche + "L'ordinateur gagne !");
			}
			else
			{
				_instructionsLabel.setText(texteFinManche + "Tu gagnes !");
			}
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

        Main.jeu.set_maxPointsGagnants(Main.jeu.get_maxPointsGagnants());

    	_joueurLabel.setFont(new Font(Main.options.getFontSize()));
    	_ordiLabel.setFont(new Font(Main.options.getFontSize()));
    	_instructionsLabel.setFont(new Font(Main.options.getFontSize()));
    	
    	switch (Main.jeu.get_maxPointsGagnants()) { // 10 vies par défaut, rien à faire donc
    		case 1:
    			
    			for (Node image : _viesJoueurLigne1HBox.getChildren()) {
    	            if(!image.getId().equals("_vie1Joueur"))
    	            {
    	            	image.setVisible(false);
    	            }
    	        }

    			for (Node image : _viesOrdiLigne1HBox.getChildren()) {
    	            if(!image.getId().equals("_vie1Ordi"))
    	            {
    	            	image.setVisible(false);
    	            }
    	        }
    			
    			_viesOrdiLigne2HBox.setVisible(false);
    			_viesJoueurLigne2HBox.setVisible(false);
    			break;
    			
    		case 5:
    			_viesOrdiLigne2HBox.setVisible(false);
    			_viesJoueurLigne2HBox.setVisible(false);
    			break;
    	}
    	
        Platform.runLater(_root::requestFocus);
    }
}
