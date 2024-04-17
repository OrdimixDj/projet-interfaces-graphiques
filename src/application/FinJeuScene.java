package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class FinJeuScene {
	@FXML private BorderPane _root;
	@FXML private Label _annonceGagnantsLabel;
	@FXML private Label _joueurLabel;
	@FXML private Label _ordiLabel;
	@FXML private ImageView _resultatJoueurImageView;
	@FXML private ImageView _resultatOrdiImageView;
	@FXML private ImageView _johnCenaImageView;
	@FXML private Button _rejouerButton;
	private final String title = "Pierre Feuille Ciseaux";
	private final static String fxmlPath = "/resources/fxml/";
	private final static String imagePath = "/resources/images/";
	private final static String cssPath = "/resources/css/";
	private Stage primaryStage;
	private GestionJeu jeu;
	private GestionOptions options;
	
	public FinJeuScene(Stage primaryStage, GestionJeu jeu, GestionOptions options)
	{
		this.primaryStage = primaryStage;
		this.jeu = jeu;
		this.options = options;
	}

	@FXML private void initialize() {
		try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlPath + "barreOutils.fxml"));
            loader.setController(new BarreOutils("finJeuScene.fxml", primaryStage, jeu, options));
            VBox barreOutils = loader.load();
            _root.setTop(barreOutils);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    	_annonceGagnantsLabel.setFont(new Font(options.getFontSize()));
    	_rejouerButton.setFont(new Font(options.getFontSize()));
    	_joueurLabel.setFont(new Font(options.getFontSize()));
    	_ordiLabel.setFont(new Font(options.getFontSize()));
    	
    	if(jeu.JoueurGagne())
    	{
    		_resultatJoueurImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/trophee.png").toString()));
    		_resultatOrdiImageView.setImage(new Image(Main.class
	        		.getResource("/resources/images/teteDeMort.png").toString()));
    		
    		String nbViesRestantesText = "";
    		
    		int nbViesRestantes = (jeu.get_maxPointsGagnants() - jeu.get_pointsOrdi());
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
    		
    		int nbViesRestantes = (jeu.get_maxPointsGagnants() - jeu.get_pointsJoueur());
    		if (nbViesRestantes == 1)
    			nbViesRestantesText = "1 VIE RESTANTE";
    		else
    			nbViesRestantesText = nbViesRestantes + " VIES RESTANTES";
    		
    		
    		_annonceGagnantsLabel.setText("TU ES MORT\nMES CONDOLÉANCES\nTU PERDS LA PARTIE\nL'ORDINATEUR EST LE GRAND GAGNANT\nAVEC SEULEMENT "
    				+ nbViesRestantesText);
    		_rejouerButton.setText("UNE REVANCHE ?\nJE SAIS PAS TOI, MAIS MOI JE FINIS PAS SUR UNE DÉFAITE\nCLIQUE ICI POUR REJOUER!!!!");
    		_johnCenaImageView.setImage(new Image(Main.class.getResource("/resources/images/johnCenaSeum.png").toString()));
    	}
    	
        Platform.runLater(_root::requestFocus);
    }
	
	@FXML private void boutonRejouer() {
		try {
			FXMLLoader fxmlLoader = null;
	        try {
	            fxmlLoader = new FXMLLoader(Main.class.getResource("/resources/fxml/jeuScene.fxml"));
	            fxmlLoader.setController(new JeuScene(primaryStage, jeu, options));
	        } catch (Exception e) {
	            System.err.println("Error during FXML load");
	        }
	        
	        Scene jeuScene = new Scene(fxmlLoader.load());
	        
	        if(options.getDarkMode())
			{
	        	jeuScene	.getStylesheets().add(getClass()
	    				.getResource("/resources/css/darkMode.css").toExternalForm());
	    		
	        	jeuScene.getRoot().lookupAll(".imageview").forEach(node -> {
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
	    		jeuScene.getStylesheets().clear();
			
	    		jeuScene.getRoot().lookupAll(".imageview").forEach(node -> {
		        	if (node instanceof ImageView && ((ImageView)node).getImage() != null) {
		        		String nomDarkMode = (((ImageView)node).getImage().getUrl());
		        		
		        		if (nomDarkMode.contains("DarkMode.png")) {
		        			nomDarkMode = nomDarkMode.replace("DarkMode.png", ".png");
			            	((ImageView)node).setImage(new Image(nomDarkMode));
		        		}
		            }
		        });
	    	}
	        
	        primaryStage.setScene(jeuScene);
	        primaryStage.setTitle(title);
	        primaryStage.sizeToScene();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
