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
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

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
	private Stage primaryStage;
	private GestionJeu jeu;
	private GestionOptions options;
	
	public JeuScene(Stage primaryStage, GestionJeu jeu, GestionOptions options)
	{
		this.primaryStage = primaryStage;
		this.jeu = jeu;
		this.options = options;
	}
	
	@FXML private void choixJoueurClicked(ActionEvent e) {
		if(jeu.get_pointsJoueur() == 0 && jeu.get_pointsOrdi() == 0) {
			_eclairDeZeus.setVisible(true);
			_instructionsLabel.setPadding(new Insets(0,40,0,0));
			jeu.Init();
		}
		
		String bId = ((Button)e.getSource()).getId().split("_")[1];

		jeu.set_nombreJoueur(Integer.valueOf(bId));
		_choixJoueurImageView.setImage(new Image(Main.class
        		.getResource("/resources/images/" + jeu.get_choix(Integer.valueOf(bId))
        		.toLowerCase() + ".png").toString()));
		
		jeu.ChoixOrdinateur();
		
		switch (jeu.get_nombreOrdi()) {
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
		int resultManche = jeu.CaculerPoints();
		modifierAffichageCoeurs(resultManche);
		modifierAffichageInstructions(resultManche);
		
		if(jeu.Gagnant()) {
			try {
		        FXMLLoader fxmlLoader = null;
		        try {
		            fxmlLoader = new FXMLLoader(Main.class.getResource(
		            		"/resources/fxml/finJeuScene.fxml"));
		            fxmlLoader.setController(new FinJeuScene(primaryStage, jeu, options));
		        } catch (Exception ev) {
		            System.err.println("Error during FXML load");
		            ev.printStackTrace();
		        }
		        
		        Scene finJeuScene = new Scene(fxmlLoader.load());
		        
		        if(options.getDarkMode())
				{
		        	finJeuScene	.getStylesheets().add(getClass()
		    					.getResource("/resources/css/darkMode.css").toExternalForm());
		    		
		        	finJeuScene.getRoot().lookupAll(".imageview").forEach(node -> {
			        	if (node instanceof ImageView && ((ImageView)node).getImage() != null) {
			        		String nomDarkMode = (((ImageView)node).getImage().getUrl());
			        		nomDarkMode = nomDarkMode.substring(nomDarkMode.lastIndexOf("/") + 1)
			        						.split("\\.")[0] + "DarkMode.png";
			        		if (Main.class.getResource("/resources/images/" + nomDarkMode) != null) {
				            	((ImageView)node).setImage(new Image(Main.class.getResource(
				            			"/resources/images/" + nomDarkMode).toString()));
			        		}
			            }
			        });
				}
		    	else
		    	{
		    		finJeuScene.getStylesheets().clear();
				
		    		finJeuScene.getRoot().lookupAll(".imageview").forEach(node -> {
			        	if (node instanceof ImageView && ((ImageView)node).getImage() != null) {
			        		String nomDarkMode = (((ImageView)node).getImage().getUrl());
			        		
			        		if (nomDarkMode.contains("DarkMode.png")) {
			        			nomDarkMode = nomDarkMode.replace("DarkMode.png", ".png");
				            	((ImageView)node).setImage(new Image(nomDarkMode));
			        		}
			            }
			        });
		    	}
		        
		        primaryStage.setScene(finJeuScene);
		        primaryStage.setTitle("Pierre Feuille Ciseaux");
		        primaryStage.sizeToScene();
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
			numCoeur = jeu.get_maxPointsGagnants() - jeu.get_pointsOrdi() + 1;
						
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
			numCoeur = jeu.get_maxPointsGagnants() - jeu.get_pointsJoueur() + 1;
			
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
			switch (jeu.get_nombreJoueur() + jeu.get_nombreOrdi()) {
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
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/resources/fxml/barreOutils.fxml"));
            loader.setController(new BarreOutils("jeuScene.fxml", primaryStage, jeu, options));
            VBox barreOutils = loader.load();
            _root.setTop(barreOutils);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        jeu.set_maxPointsGagnants(jeu.get_maxPointsGagnants());

    	_joueurLabel.setFont(new Font(options.getFontSize()));
    	_ordiLabel.setFont(new Font(options.getFontSize()));
    	_instructionsLabel.setFont(new Font(options.getFontSize()));
    	
    	switch (jeu.get_maxPointsGagnants()) { // 10 vies par défaut, rien à faire donc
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
