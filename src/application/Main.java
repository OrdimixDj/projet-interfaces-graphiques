package application;
	
import java.io.IOException;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class Main extends Application {
	private final String title = "Pierre Feuille Ciseaux";
	private final static String fxmlPath = "/resources/fxml/";
	private final static String imagePath = "/resources/images/";
	private final static String cssPath = "/resources/css/";
	

	@Override
	public void start(Stage primaryStage) {
		GestionJeu jeu = new GestionJeu();
		GestionOptions options = new GestionOptions();
		
		try {
			FXMLLoader fxmlLoader = null;
	        try {
	            fxmlLoader = new FXMLLoader(Main.class.getResource(fxmlPath + "introPage.fxml"));
	            fxmlLoader.setController(new IntroPage(primaryStage, jeu, options));
	        } catch (Exception e) {
	            System.err.println("Error during FXML load");
	        }
	        
	        Scene newScene = new Scene(fxmlLoader.load());
	        
			if(options.getDarkMode())
			{
				newScene	.getStylesheets().add(getClass()
	    					.getResource(cssPath + "darkMode.css").toExternalForm());
	    		
	    		newScene.getRoot().lookupAll(".imageview").forEach(node -> {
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
	    		newScene.getStylesheets().clear();
			
	    		newScene.getRoot().lookupAll(".imageview").forEach(node -> {
		        	if (node instanceof ImageView && ((ImageView)node).getImage() != null) {
		        		String nomDarkMode = (((ImageView)node).getImage().getUrl());
		        		
		        		if (nomDarkMode.contains("DarkMode.png")) {
		        			nomDarkMode = nomDarkMode.replace("DarkMode.png", ".png");
			            	((ImageView)node).setImage(new Image(nomDarkMode));
		        		}
		            }
		        });
	    	}
			
			primaryStage.setScene(newScene);
	        primaryStage.setTitle(title);
	        primaryStage.sizeToScene();
            primaryStage.setResizable(false);
            primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
