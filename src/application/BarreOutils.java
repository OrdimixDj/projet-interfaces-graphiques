package application;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BarreOutils {
	@FXML private Label _title;
	@FXML private ImageView _rejouerButtonImageView;
	@FXML private ImageView _optionsButtonImageView;
	@FXML private ImageView _informationsButtonImageView;
	@FXML private ImageView _quitterButtonImageView;
	private final String title = "Pierre Feuille Ciseaux";
	private final static String fxmlPath = "/resources/fxml/";
	private final static String imagePath = "/resources/images/";
	private final static String cssPath = "/resources/css/";
	private String fxmlScene;
	private Stage primaryStage;
	private GestionJeu jeu;
	private GestionOptions options;
	
	public BarreOutils(String fxmlScene, Stage primaryStage, GestionJeu jeu, GestionOptions options) {
		this.fxmlScene = fxmlScene;
		this.options = options;
		this.jeu = jeu;
		this.primaryStage = primaryStage;
	}
	
	private void modifyStageJeuScene() throws IOException {
		FXMLLoader fxmlLoader = null;
        try {
            fxmlLoader = new FXMLLoader(Main.class.getResource(fxmlPath + "jeuScene.fxml"));
            fxmlLoader.setController(new JeuScene(primaryStage, new GestionJeu(), options));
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
	}
	
	@FXML private void boutonRejouer() {
		if(fxmlScene.equals("introPage.fxml") || fxmlScene.equals("finJeuScene.fxml"))
		{
			try {
				modifyStageJeuScene();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else
		{
			String contentText = "Es-tu sûr de vouloir continuer et commencer une nouvelle partie ?\n"
					+ "Cela entraînera la réinitialisation de la partie en cours.\n"
					+ "Cette action est IRRÉVERSIBLE !";
			
			Optional<ButtonType> reponse = afficherActionIrreversibleAlert(contentText);
					
			if (reponse.isPresent() && reponse.get() == ButtonType.YES)
			{
				try {
					modifyStageJeuScene();
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
		}		
	}
	
	private Optional<ButtonType> afficherActionIrreversibleAlert(String contentText) {
		Alert dialog = new Alert(AlertType.WARNING);

		dialog.getButtonTypes().setAll(ButtonType.YES, ButtonType.NO);
		
		Button yesButton = (Button)dialog.getDialogPane().lookupButton(ButtonType.YES);
        yesButton.setStyle("-fx-background-color: #FFAB00; -fx-text-fill: white;");
		
		dialog.setTitle("Action irréversible");
		dialog.setHeaderText("Action irréversible");
		dialog.setContentText(contentText);

		
        Label label = new Label(contentText);
        label.setWrapText(true);

        VBox vbox = new VBox();
        vbox.getChildren().add(label);

        dialog.getDialogPane().setContent(vbox);
		
		dialog.getDialogPane().setStyle("-fx-font-size: " + options.getFontSize());

		if(options.getDarkMode())
        {
        	dialog.getDialogPane()	.getStylesheets().add(getClass()
									.getResource(cssPath + "darkMode.css").toExternalForm());
        }
		
		return dialog.showAndWait();
	}
	
	@FXML private void boutonQuitter() {
		try {
            Dialog<ButtonType> dialog = new Dialog<>();
				 
			dialog.setTitle("Quitter le jeu");
			
			HBox root = new HBox();
			
	        Image image = new Image(Main.class
	        		.getResource(imagePath + "hommeTriste.png").toString());
	        ImageView imageView = new ImageView(image);

	        imageView.setFitHeight(150);
	        imageView.setPreserveRatio(true);

			dialog.setHeaderText("Fermer le jeu");
	        Label avertissement = new Label("Ceci va fermer le jeu.\n"
	        								+ "Cette action est IRRÉVERSIBLE !\n"
	        								+ "Êtes-vous certain de vouloir accomplir cet acte ?");

	        dialog.getDialogPane().setStyle("-fx-font-size: " + options.getFontSize());
	        
	        root.getChildren().addAll(imageView, avertissement);
	        root.setAlignment(Pos.CENTER);

	        dialog.getDialogPane().setContent(root);

	        ButtonType buttonTypeOk = new ButtonType("Fermer", ButtonData.YES);
			ButtonType buttonTypeCancel = new ButtonType ("Annuler", ButtonData.CANCEL_CLOSE);
	        dialog.getDialogPane().getButtonTypes().addAll(buttonTypeOk, buttonTypeCancel);
			
			Button acceptButton = (Button)dialog.getDialogPane().lookupButton(buttonTypeOk);
	        acceptButton.setStyle("-fx-background-color: red; -fx-text-fill: white;");
			
	        if(options.getDarkMode())
	        {
	        	dialog.getDialogPane()	.getStylesheets().add(getClass()
    									.getResource(cssPath + "darkMode.css").toExternalForm());
	        }

	        Optional<ButtonType> reponse = dialog.showAndWait();
			

			if (reponse.get() == buttonTypeOk)
				Platform.exit();
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
	
	@FXML private void afficherDialog(ActionEvent ev) {
		try {
			String bId = ((Button)ev.getSource()).getId();
			
            Dialog<Void> dialog = new Dialog<>();
			FXMLLoader fxmlLoader = new FXMLLoader();
			
			ButtonType buttonTypeOk = new ButtonType("OK", ButtonData.OK_DONE);
	        dialog.getDialogPane().getButtonTypes().addAll(buttonTypeOk);
			
			if(bId.equals("_informationsButton"))
			{
				 fxmlLoader = new FXMLLoader(Main.class.getResource(
            			fxmlPath + "informationsBoiteDeDialogue.fxml"));
		         fxmlLoader.setController(new InformationsBoiteDeDialogue(options));
				 dialog.setTitle("Informations");
			}
			else // if(bId.equals("_optionsButton")
			{
				 fxmlLoader = new FXMLLoader(Main.class.getResource(
	            			fxmlPath + "optionsBoiteDeDialogue.fxml"));
		         fxmlLoader.setController(new OptionsBoiteDeDialogue(primaryStage, jeu, options));
				 dialog.setTitle("Options");
				 DialogPane dialogPane = dialog.getDialogPane();
				 dialogPane.setStyle("-fx-background-color: F8CECC;");
				 int ancienNbVies = jeu.get_maxPointsGagnants();
			     ((Button)dialogPane.lookupButton(buttonTypeOk)).setOnAction(e -> {
			            if(fxmlScene.equals("jeuScene.fxml") && jeu.get_maxPointsGagnants() != ancienNbVies)
			            {
			            	String contentText = "Es-tu sûr de vouloir continuer et changer le nombre de vie par joueur ?\n"
			    					+ "Cela entraînera la réinitialisation de la partie en cours.\n"
			    					+ "Cette action est IRRÉVERSIBLE !";
			    			
			    			Optional<ButtonType> reponse = afficherActionIrreversibleAlert(contentText);
			    					
			    			if (reponse.isPresent() && reponse.get() == ButtonType.YES)
			    			{
			    				try {
			    					modifyStageJeuScene();
			    				} catch(Exception ex) {
			    					ex.printStackTrace();
			    				}
			    			}
			    			else if (reponse.isPresent() && reponse.get() == ButtonType.NO)
			    			{
			    				jeu.set_maxPointsGagnants(ancienNbVies);
			    			}
			            }
			            else if (!fxmlScene.equals("jeuScene.fxml") && jeu.get_maxPointsGagnants() != ancienNbVies)
			            {
			            	if(fxmlScene.equals("jeuScene.fxml"))
			            	{
			            		try {
			    					modifyStageJeuScene();
			    				} catch(Exception ex) {
			    					ex.printStackTrace();
			    				}
			            	}
			            }
			            dialog.close();
			     });
			}
			
	        dialog.getDialogPane().setContent((BorderPane)fxmlLoader.load());
	        
	        if(options.getDarkMode())
	        {
	        	dialog.getDialogPane()	.getStylesheets().add(getClass()
    									.getResource(cssPath + "darkMode.css").toExternalForm());
	        }

			dialog.showAndWait();
			
			if(bId.equals("_optionsButton"))
			{
				
				primaryStage.getScene().getRoot().lookupAll(".button").forEach(node -> {
		            if (node instanceof Button && !(((Button)node).getText().isEmpty())) {
		            	if(((Button)node).getStyle().contains("-fx-background-color")) {
		            		((Button)node).setStyle("-fx-background-color: #F9EB60; -fx-font-size: " + options.getFontSize());
		            	}
		            	else {
			                ((Button)node).setStyle("-fx-font-size: " + options.getFontSize());
		            	}
		            }
		        });

				primaryStage.getScene().getRoot().lookupAll(".label").forEach(node -> {
		        	if (node instanceof Label) {
		        		if (((Label)node).getStyle().contains("-fx-background-color")) {
			            	((Label)node).setStyle("-fx-font-weight: bold; -fx-background-color: white; -fx-font-size: " + options.getFontSize());
		        		}
			            else if (((Label)node).getStyle().contains("-fx-font-weight")) {
			            	((Label)node).setStyle("-fx-font-weight: bold; -fx-font-size: " + options.getFontSize());
		        		} else {
			            	((Label)node).setStyle("-fx-font-size: " + options.getFontSize());
		        		}
		            }
		        });
			}
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
	@FXML private void initialize() {
		_title.setStyle("-fx-font-weight: bold; -fx-font-size: "
						+ options.getFontSize());
		
		if(options.getDarkMode())
		{
			ArrayList<ImageView> imgButtons = new ArrayList<>(List.of(
					_rejouerButtonImageView,
					_optionsButtonImageView,
					_informationsButtonImageView,
					_quitterButtonImageView));
			
			for(ImageView node: imgButtons)
			{
				String nomDarkMode = (((ImageView)node).getImage().getUrl());
        		nomDarkMode = nomDarkMode.substring(nomDarkMode.lastIndexOf("/") + 1)
        						.split("\\.")[0] + "DarkMode.png";
        		if (Main.class.getResource(imagePath + nomDarkMode) != null) {
	            	((ImageView)node).setImage(new Image(Main.class.getResource(
	            			imagePath + nomDarkMode).toString()));
        		}
			}
		}
	}
}
