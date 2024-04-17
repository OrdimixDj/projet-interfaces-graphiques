package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class IntroPage {
	@FXML private BorderPane _root;
	@FXML private Button _startButton;
	private Stage primaryStage;
	private GestionJeu jeu;
	private GestionOptions options;
	
	public IntroPage(Stage primaryStage, GestionJeu jeu, GestionOptions options)
	{
		this.primaryStage = primaryStage;
		this.jeu = jeu;
		this.options = options;
	}
	
	@FXML private void startButtonClicked() {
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
	        primaryStage.setTitle("Pierre Feuille Ciseaux");
	        primaryStage.sizeToScene();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@FXML private void initialize() {
		try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/resources/fxml/barreOutils.fxml"));
            loader.setController(new BarreOutils("introPage.fxml", primaryStage, jeu, options));
            VBox barreOutils = loader.load();
            _root.setTop(barreOutils);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        _startButton.setFont(new Font(options.getFontSize()));

        Platform.runLater(_root::requestFocus);
    }
}
