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
	private final String title = "Pierre Feuille Ciseaux";
	private final static String fxmlPath = "/resources/fxml/";
	private final static String imagePath = "/resources/images/";
	private final static String cssPath = "/resources/css/";
	private Stage primaryStage;
	private GestionJeu jeu;
	private GestionOptions options;
	
	public IntroPage(Stage primaryStage, GestionOptions options)
	{
		this.primaryStage = primaryStage;
		this.options = options;
		jeu = new GestionJeu();
	}
	
	@FXML private void startButtonClicked() {
		try {
	        
	        FXMLLoader fxmlLoader = null;
	        try {
	            fxmlLoader = new FXMLLoader(Main.class.getResource(fxmlPath + "jeuScene.fxml"));
	            fxmlLoader.setController(new JeuScene(primaryStage, jeu, options));
	        } catch (Exception e) {
	            System.err.println("Error during FXML load");
	        }
	        
	        Scene jeuScene = new Scene(fxmlLoader.load());

	        if(options.getDarkMode())
			{
	        	jeuScene	.getStylesheets().add(getClass()
	    				.getResource(cssPath + "darkMode.css").toExternalForm());
	    		
	        	jeuScene.getRoot().lookupAll(".imageview").forEach(node -> {
		        	if (node instanceof ImageView && ((ImageView)node).getImage() != null) {
		        		String nomDarkMode = (((ImageView)node).getImage().getUrl());
		        		nomDarkMode = nomDarkMode.substring(nomDarkMode.lastIndexOf("/") + 1)
		        						.split("\\.")[0] + "DarkMode.png";
		        		if (Main.class.getResource(imagePath + nomDarkMode) != null) {
			            	((ImageView)node).setImage(new Image(Main.class.getResource(
			            			imagePath + nomDarkMode).toString()));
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
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@FXML private void initialize() {
		try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlPath + "barreOutils.fxml"));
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
