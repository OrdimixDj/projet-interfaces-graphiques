package application;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Hyperlink;
import javafx.scene.layout.BorderPane;

public class BarreOutils {
	@FXML private void boutonQuitter() {
		Platform.exit();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}
