package application;

import java.awt.Desktop;
import java.net.URI;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

public class InformationsBoiteDeDialogue {
	@FXML private Label _informationsTitleLabel;
	@FXML private VBox _informationsVBox;
	private GestionOptions options;
	
	public InformationsBoiteDeDialogue(GestionOptions options)
	{
		this.options = options;
	}
	
	@FXML private void hyperlinkClicked(ActionEvent ev) {
		String hId = ((Hyperlink)ev.getSource()).getId();
		try {
			if(hId.equals("_faqHyperlink"))
				Desktop.getDesktop().browse(new URI("https://bit.ly/3PNqDba"));
			else if(hId.equals("_phoneHyperlink"))
				Desktop.getDesktop().browse(new URI("https://bit.ly/4azyVf4"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// type: 1 pour VBox, 2 pour HBox ==> procédure récursive
	private void recursiveSizeChange(Object box, int type) {
		switch(type) {
			case 1:
				for (Node node : ((VBox)box).getChildren()) {
		            if (node instanceof Label) {
		            	((Label)node).setStyle("-fx-font-size: " + options.getFontSize());
		            }
		            else if(node instanceof Hyperlink) {
		            	((Hyperlink)node).setStyle("-fx-font-size: " + options.getFontSize());
		            }
		            else if(node instanceof VBox) {
		            	recursiveSizeChange(node, 1);
		            }
		            else if(node instanceof HBox) {
		            	recursiveSizeChange(node, 2);
		            }
		        }
				break;
				
			case 2:
				for (Node node : ((HBox)box).getChildren()) {
		            if (node instanceof Label) {
		            	((Label)node).setStyle("-fx-font-size: " + options.getFontSize());
		            }
		            else if(node instanceof Hyperlink) {
		            	((Hyperlink)node).setStyle("-fx-font-size: " + options.getFontSize());
		            }
		            else if(node instanceof VBox) {
		            	recursiveSizeChange(node, 1);
		            }
		            else if(node instanceof HBox) {
		            	recursiveSizeChange(node, 2);
		            }
		        }
				break;
		}
	}
	
	@FXML private void initialize() {
		_informationsTitleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: " + options.getFontSize()*24/10);
		recursiveSizeChange(_informationsVBox, 1);
	}
}
