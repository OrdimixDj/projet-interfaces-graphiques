package application;

import java.io.IOException;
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
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

public class BarreOutils {
	@FXML private Label _title;
	@FXML private void boutonRejouer() {
		if(Main.primaryStage.getScene().getClass().equals(IntroPage.class))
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
			Alert dialog = new Alert(AlertType.WARNING);

	        ButtonType buttonTypeYes = new ButtonType("OUI", ButtonData.YES);
			ButtonType buttonTypeNo = new ButtonType ("NON", ButtonData.NO);
	        dialog.getDialogPane().getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);
			
			Button yesButton = (Button)dialog.getDialogPane().lookupButton(buttonTypeYes);
	        yesButton.setStyle("-fx-background-color: #FFAB00; -fx-text-fill: white;");
			
			dialog.setTitle("Action irréversible");
			dialog.setHeaderText("Relancer une nouvelle partie");
			dialog.setContentText("Es-tu sûr de vouloir continuer et commencer une nouvelle partie ?\n"
					+ "Cela entraînera la réinitialisation de la partie en cours.\n"
					+ "Cette action est IRRÉVERSIBLE !");

			dialog.getDialogPane().setStyle("-fx-font-size: " + Main.fontSize*Main.fontCoef);

			Optional<ButtonType> reponse = dialog.showAndWait();
			
			if (reponse.get() == buttonTypeYes)
			{
				try {
					Main.modifyPrimaryStage(Main.sceneCreate("jeuScene.fxml",
							JeuScene.class), Main.title);
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
		}		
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
	        
	        Label avertissement = new Label("Ceci va fermer le jeu.\n"
	        								+ "Cette action est IRRÉVERSIBLE !\n"
	        								+ "Êtes-vous certain de vouloir accomplir cet acte ?");

	        dialog.getDialogPane().setStyle("-fx-font-size: " + Main.fontSize*Main.fontCoef);
	        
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
			if(bId.equals("_informationsButton"))
			{
				 fxmlLoader = new FXMLLoader(Main.class.getResource(
            			Main.fxmlPath + "informationsBoiteDeDialogue.fxml"));
		         fxmlLoader.setController(new InformationsBoiteDeDialogue());
				 dialog.setTitle("Informations");
			}
			else
			{
				 fxmlLoader = new FXMLLoader(Main.class.getResource(
	            			Main.fxmlPath + "optionsBoiteDeDialogue.fxml"));
		         fxmlLoader.setController(new OptionsBoiteDeDialogue());
				 dialog.setTitle("Options");
			}
			
	        dialog.getDialogPane().setContent((BorderPane)fxmlLoader.load());

	        ButtonType buttonTypeOk = new ButtonType("OK", ButtonData.OK_DONE);
	        dialog.getDialogPane().getButtonTypes().addAll(buttonTypeOk);

			dialog.showAndWait();
			
			if(bId.equals("_optionsButton"))
			{
				Main.primaryStage.getScene().getRoot().lookupAll(".button").forEach(node -> {
		            if (node instanceof Button && !(((Button)node).getText().isEmpty())) {
		                ((Button)node).setStyle("-fx-font-size: " + Main.fontSize*Main.fontCoef);
		            }
		        });

				Main.primaryStage.getScene().getRoot().lookupAll(".label").forEach(node -> {
		        	if (node instanceof Label) {
		        		if (((Label)node).getStyle().contains("-fx-font-weight")) {
			            	((Label)node).setStyle("-fx-font-weight: bold; -fx-font-size: " + Main.fontSize*Main.fontCoef);
		        		} else {
			            	((Label)node).setStyle("-fx-font-size: " + Main.fontSize*Main.fontCoef);
		        		}
		            }
		        });
			}
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
	@FXML private void initialize() {
		_title.setStyle("-fx-font-size: " + Main.fontSize*Main.fontCoef);
	}
}
