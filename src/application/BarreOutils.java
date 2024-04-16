package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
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

public class BarreOutils {
	@FXML private Label _title;
	@FXML private ImageView _rejouerButtonImageView;
	@FXML private ImageView _optionsButtonImageView;
	@FXML private ImageView _informationsButtonImageView;
	@FXML private ImageView _quitterButtonImageView;
	
	@FXML private void boutonRejouer() {
		if(!Main.enPartie)
		{
			try {
				Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
						JeuScene.class), Main.title);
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
					Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
							JeuScene.class), Main.title);
					Main.enPartie = false;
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

		dialog.getDialogPane().setStyle("-fx-font-size: " + Main.options.getFontSize());

		return dialog.showAndWait();
	}
	
	@FXML private void boutonQuitter() {
		try {
            Dialog<ButtonType> dialog = new Dialog<>();
				 
			dialog.setTitle("Quitter le jeu");
			
			HBox root = new HBox();
			
	        Image image = new Image(Main.class
	        		.getResource("/resources/images/hommeTriste.png").toString());
	        ImageView imageView = new ImageView(image);

	        imageView.setFitHeight(150);
	        imageView.setPreserveRatio(true);

			dialog.setHeaderText("Fermer le jeu");
	        Label avertissement = new Label("Ceci va fermer le jeu.\n"
	        								+ "Cette action est IRRÉVERSIBLE !\n"
	        								+ "Êtes-vous certain de vouloir accomplir cet acte ?");

	        dialog.getDialogPane().setStyle("-fx-font-size: " + Main.options.getFontSize());
	        
	        root.getChildren().addAll(imageView, avertissement);
	        root.setAlignment(Pos.CENTER);

	        dialog.getDialogPane().setContent(root);

	        ButtonType buttonTypeOk = new ButtonType("Fermer", ButtonData.YES);
			ButtonType buttonTypeCancel = new ButtonType ("Annuler", ButtonData.CANCEL_CLOSE);
	        dialog.getDialogPane().getButtonTypes().addAll(buttonTypeOk, buttonTypeCancel);
			
			Button acceptButton = (Button)dialog.getDialogPane().lookupButton(buttonTypeOk);
	        acceptButton.setStyle("-fx-background-color: red; -fx-text-fill: white;");
			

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
            			Main.fxmlPath + "informationsBoiteDeDialogue.fxml"));
		         fxmlLoader.setController(new InformationsBoiteDeDialogue());
				 dialog.setTitle("Informations");
			}
			else // if(bId.equals("_optionsButton")
			{
				 fxmlLoader = new FXMLLoader(Main.class.getResource(
	            			Main.fxmlPath + "optionsBoiteDeDialogue.fxml"));
		         fxmlLoader.setController(Main.options);
				 dialog.setTitle("Options");
				 DialogPane dialogPane = dialog.getDialogPane();
				 dialogPane.setStyle("-fx-background-color: F8CECC;");
				 int ancienNbVies = Main.jeu.get_maxPointsGagnants();
			     ((Button)dialogPane.lookupButton(buttonTypeOk)).setOnAction(e -> {
			            if(Main.enPartie && Main.jeu.get_maxPointsGagnants() != ancienNbVies)
			            {
			            	String contentText = "Es-tu sûr de vouloir continuer et changer le nombre de vie par joueur ?\n"
			    					+ "Cela entraînera la réinitialisation de la partie en cours.\n"
			    					+ "Cette action est IRRÉVERSIBLE !";
			    			
			    			Optional<ButtonType> reponse = afficherActionIrreversibleAlert(contentText);
			    					
			    			if (reponse.isPresent() && reponse.get() == ButtonType.YES)
			    			{
			    				try {
			    					Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
			    							JeuScene.class), Main.title);
			    					Main.enPartie = false;
			    				} catch(Exception ex) {
			    					ex.printStackTrace();
			    				}
			    			}
			    			else if (reponse.isPresent() && reponse.get() == ButtonType.NO)
			    			{
			    				Main.jeu.set_maxPointsGagnants(ancienNbVies);
			    			}
			            }
			            else if (!Main.enPartie && Main.jeu.get_maxPointsGagnants() != ancienNbVies)
			            {
			            	if(Main.actualFxml.equals("jeuScene.fxml"))
			            	{
			            		try {
			    					Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
			    							JeuScene.class), Main.title);
			    					Main.enPartie = false;
			    				} catch(Exception ex) {
			    					ex.printStackTrace();
			    				}
			            	}
			            }
			            
			            dialog.close();
			     });
			}
			
	        dialog.getDialogPane().setContent((BorderPane)fxmlLoader.load());

			dialog.showAndWait();
			
			if(bId.equals("_optionsButton"))
			{
				
				Main.primaryStage.getScene().getRoot().lookupAll(".button").forEach(node -> {
		            if (node instanceof Button && !(((Button)node).getText().isEmpty())) {
		            	if(((Button)node).getStyle().contains("-fx-background-color")) {
		            		((Button)node).setStyle("-fx-background-color: #F9EB60; -fx-font-size: " + Main.options.getFontSize());
		            	}
		            	else {
			                ((Button)node).setStyle("-fx-font-size: " + Main.options.getFontSize());
		            	}
		            }
		        });

				Main.primaryStage.getScene().getRoot().lookupAll(".label").forEach(node -> {
		        	if (node instanceof Label) {
		        		if (((Label)node).getStyle().contains("-fx-background-color")) {
			            	((Label)node).setStyle("-fx-font-weight: bold; -fx-background-color: white; -fx-font-size: " + Main.options.getFontSize());
		        		}
			            else if (((Label)node).getStyle().contains("-fx-font-weight")) {
			            	((Label)node).setStyle("-fx-font-weight: bold; -fx-font-size: " + Main.options.getFontSize());
		        		} else {
			            	((Label)node).setStyle("-fx-font-size: " + Main.options.getFontSize());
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
						+ Main.options.getFontSize());
		
		if(Main.options.getDarkMode())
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
        		if (Main.class.getResource(Main.imagePath + nomDarkMode) != null) {
	            	((ImageView)node).setImage(new Image(Main.class.getResource(
	            			Main.imagePath + nomDarkMode).toString()));
        		}
			}
		}
	}
}
